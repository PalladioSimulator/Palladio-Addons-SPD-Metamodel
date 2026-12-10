#!/usr/bin/env python3
"""Enact one elasticity policy against Palladio views.

Dispatch is the catalog patternId (assembly replica, infrastructure pool,
competing consumers). The group's cardinalitySemantics must match the
definition's default, or the step is refused. The delta is the integer the
interpreter has already decided. Writes the three views and prints a JSON
report. The repository is copied and not rewritten.

Exit status: 0 applied, 2 refused, 1 usage or input error.
"""

from __future__ import annotations

import argparse
import copy
import json
import shutil
import sys
import xml.etree.ElementTree as ET
from pathlib import Path


XSI = "http://www.w3.org/2001/XMLSchema-instance"


def local(tag: str) -> str:
    return tag.rsplit("}", 1)[-1]


def children(parent: ET.Element, name: str) -> list[ET.Element]:
    return [c for c in list(parent) if local(c.tag) == name]


def walk(root: ET.Element):
    yield root
    for child in root:
        yield from walk(child)


def ident(el: ET.Element) -> str | None:
    return el.get("id")


def href_id(value: str | None) -> str | None:
    if not value:
        return None
    token = value.split()[0]
    return token.rsplit("#", 1)[-1]


def style_like(example: str | None, new_id: str) -> str:
    if example and "#" in example:
        return example.rsplit("#", 1)[0] + "#" + new_id
    return new_id


PATTERN_BY_DEFINITION = {
    "_pd_infraPool": "elasticity.pcm.infraPool",
    "_pd_assemblyReplica": "elasticity.pcm.assemblyReplica",
    "_pd_competingConsumer": "elasticity.pcm.competingConsumer",
}

EXPECTED_CARDINALITY = {
    "elasticity.pcm.infraPool": "INFRASTRUCTURE_POOL",
    "elasticity.pcm.assemblyReplica": "HOMOGENEOUS_REPLICA",
    "elasticity.pcm.competingConsumer": "CONSUMER_POOL",
}


def _suffix_index(value: str | None, stem: str, marker: str) -> int | None:
    if not value or not value.startswith(stem + marker):
        return None
    tail = value[len(stem) + len(marker) :]
    return int(tail) if tail.isdigit() else None


def next_index(ids: list[str]) -> int:
    best = 0
    for value in ids:
        head, sep, tail = value.rpartition("_r")
        if sep and tail.isdigit():
            best = max(best, int(tail))
    return best + 1


def retag_ids(el: ET.Element, suffix: str) -> None:
    current = ident(el)
    if current:
        el.set("id", current + suffix)
    name = el.get("entityName")
    if name:
        el.set("entityName", name + suffix)
    for child in list(el):
        retag_ids(child, suffix)


class Model:
    def __init__(self, system: Path, allocation: Path, environment: Path, viewpoint: Path):
        self.system_path = system
        self.allocation_path = allocation
        self.environment_path = environment
        self.viewpoint_path = viewpoint
        self.system = ET.parse(system).getroot()
        self.allocation = ET.parse(allocation).getroot()
        self.environment = ET.parse(environment).getroot()
        self.viewpoint = ET.parse(viewpoint).getroot()

    def assembly(self, assembly_id: str) -> ET.Element:
        for el in children(self.system, "assemblyContexts__ComposedStructure"):
            if ident(el) == assembly_id:
                return el
        raise KeyError(assembly_id)

    def allocations_of(self, assembly_id: str) -> list[ET.Element]:
        return [
            el
            for el in children(self.allocation, "allocationContexts_Allocation")
            if href_id(el.get("assemblyContext_AllocationContext")) == assembly_id
        ]

    def container_of(self, assembly_id: str) -> str:
        found = self.allocations_of(assembly_id)
        if not found:
            raise KeyError(f"no allocation for {assembly_id}")
        container = href_id(found[0].get("resourceContainer_AllocationContext"))
        if container is None:
            raise KeyError(assembly_id)
        return container

    def container(self, container_id: str) -> ET.Element:
        for el in children(self.environment, "resourceContainer_ResourceEnvironment"):
            if ident(el) == container_id:
                return el
        raise KeyError(container_id)

    def linking_for(self, container_id: str, explicit: str | None) -> ET.Element:
        links = children(self.environment, "linkingResources__ResourceEnvironment")
        if explicit:
            for el in links:
                if ident(el) == explicit:
                    return el
            raise KeyError(explicit)
        for el in links:
            ids = [href_id(tok) for tok in (el.get("connectedResourceContainers_LinkingResource") or "").split()]
            if container_id in ids:
                return el
        raise KeyError(f"no linking resource connects {container_id}")

    def pool_containers(self, unit_container: str, link: ET.Element) -> list[str]:
        ids = [href_id(tok) for tok in (link.get("connectedResourceContainers_LinkingResource") or "").split()]
        pool = []
        for cid in ids:
            if cid == unit_container or _suffix_index(cid, unit_container, "_r") is not None or _suffix_index(cid, unit_container, "_i") is not None:
                pool.append(cid)
        if unit_container not in pool:
            pool.insert(0, unit_container)
        return pool

    def group_members(self, unit_id: str, component: str, pool: set[str], balancer_id: str | None) -> list[str]:
        members = []
        for asm in children(self.system, "assemblyContexts__ComposedStructure"):
            aid = ident(asm)
            if aid is None or aid == balancer_id:
                continue
            if aid == unit_id or (_suffix_index(aid, unit_id, "_r") is not None and self.container_of(aid) in pool):
                members.append(aid)
        return members


def group_of(policy: ET.Element, viewpoint: ET.Element) -> ET.Element:
    target = policy.get("target")
    if target and target.startswith("//"):
        # e.g. //@scalableArchitecture/@groups.0
        index = int(target.rsplit(".", 1)[-1])
        arch = next(el for el in viewpoint if local(el.tag) == "scalableArchitecture")
        return children(arch, "groups")[index]
    for el in walk(viewpoint):
        if local(el.tag) == "groups" and ident(el) == href_id(target):
            return el
    raise KeyError(target or "")


def role_ref(group: ET.Element, role_name: str) -> str | None:
    aliases = {
        "unit": {"unit", "_rt_replica_unit", "_rt_infra_unit", "_rt_cc_unit"},
        "loadBalancer": {"loadBalancer", "_rt_replica_lb"},
        "linkingResource": {"linkingResource", "_rt_infra_linking"},
        "environment": {"environment", "_rt_infra_environment"},
        "broker": {"broker", "_rt_cc_broker"},
        "queue": {"queue", "_rt_cc_queue"},
    }[role_name]
    for filling in walk(group):
        if local(filling.tag) != "roleFillings":
            continue
        token = (filling.get("role") or "").rsplit("#", 1)[-1]
        if token in aliases:
            return filling.get("elementRef")
    return None


def size_bounds(group: ET.Element) -> tuple[int | None, int | None]:
    for el in walk(group):
        if local(el.tag) != "groupConstraints":
            continue
        kind = el.get(f"{{{XSI}}}type") or ""
        if "TargetGroupSizeConstraint" in kind or el.get("minSize") or el.get("maxSize"):
            minimum = int(el.get("minSize")) if el.get("minSize") else None
            maximum = int(el.get("maxSize")) if el.get("maxSize") else None
            return minimum, maximum
    return None, None


def find_policy(viewpoint: ET.Element, policy_id: str) -> ET.Element:
    for el in walk(viewpoint):
        if local(el.tag) == "policies" and ident(el) == policy_id:
            return el
    raise KeyError(policy_id)


def derive_per_host(model: Model, unit_container: str) -> int:
    count = 0
    arch = next(el for el in model.viewpoint if local(el.tag) == "scalableArchitecture")
    for group in children(arch, "groups"):
        if group.get("cardinalitySemantics") != "HOMOGENEOUS_REPLICA":
            continue
        ref = role_ref(group, "unit")
        if ref is None:
            continue
        try:
            if model.container_of(href_id(ref) or "") == unit_container:
                count += 1
        except KeyError:
            continue
    return max(count, 1)


def scale_out(model: Model, unit_id: str, balancer_id: str | None, unit_container: str, link: ET.Element, per_host: int, pool: list[str], members: list[str]) -> tuple[str, list[str]]:
    loads = {cid: 0 for cid in pool}
    for mid in members:
        loads[model.container_of(mid)] = loads.get(model.container_of(mid), 0) + 1
    dest = next((cid for cid in pool if loads.get(cid, 0) < per_host), None)
    created: list[str] = []
    rule = "replica-with-room"
    connector = None
    if balancer_id:
        connector = next(
            (
                c
                for c in children(model.system, "connectors__ComposedStructure")
                if href_id(c.get("providingAssemblyContext_AssemblyConnector")) == unit_id
                and href_id(c.get("requiringAssemblyContext_AssemblyConnector")) == balancer_id
            ),
            None,
        )
        if connector is None:
            raise Refusal("no connector from the partner assembly to the unit")
    if dest is None:
        rule = "replica-without-room"
        index = next_index([ident(c) or "" for c in children(model.environment, "resourceContainer_ResourceEnvironment")])
        clone = copy.deepcopy(model.container(unit_container))
        retag_ids(clone, f"_r{index}")
        # retag_ids suffixes the original id, so _rc_app becomes _rc_app_rN. Keep that.
        model.environment.append(clone)
        dest = ident(clone)
        created.append(dest or "")
        existing = model.environment and link.get("connectedResourceContainers_LinkingResource") or ""
        example = existing.split()[0] if existing.split() else unit_container
        joined = (existing + " " + style_like(example, dest or "")).strip()
        link.set("connectedResourceContainers_LinkingResource", joined)
        pool.append(dest or "")
    index = next_index(members)
    asm = copy.deepcopy(model.assembly(unit_id))
    asm.set("id", f"{unit_id}_r{index}")
    asm.set("entityName", f"{model.assembly(unit_id).get('entityName')}_r{index}")
    model.system.append(asm)
    created.append(ident(asm) or "")
    if connector is not None:
        cloned = copy.deepcopy(connector)
        cloned.set("id", f"{ident(connector)}_r{index}")
        cloned.set("entityName", f"{connector.get('entityName')}_r{index}")
        cloned.set(
            "providingAssemblyContext_AssemblyConnector",
            style_like(connector.get("providingAssemblyContext_AssemblyConnector"), ident(asm) or ""),
        )
        model.system.append(cloned)
        created.append(ident(cloned) or "")
    sample = model.allocations_of(unit_id)[0]
    alloc = ET.Element("allocationContexts_Allocation")
    alloc.set("id", f"_alloc_{unit_id}_r{index}")
    alloc.set(
        "assemblyContext_AllocationContext",
        style_like(sample.get("assemblyContext_AllocationContext"), ident(asm) or ""),
    )
    alloc.set(
        "resourceContainer_AllocationContext",
        style_like(sample.get("resourceContainer_AllocationContext"), dest or ""),
    )
    model.allocation.append(alloc)
    created.append(ident(alloc) or "")
    members.append(ident(asm) or "")
    return rule, created


def scale_in(model: Model, unit_id: str, unit_container: str, link: ET.Element, members: list[str]) -> tuple[str, list[str]]:
    clones = [mid for mid in members if mid != unit_id]
    if not clones:
        raise Refusal("the unit assembly is not removed")
    victim = max(clones, key=lambda mid: int(mid.rpartition("_r")[2]) if mid.rpartition("_r")[2].isdigit() else -1)
    removed = [victim]
    container = model.container_of(victim)
    for el in list(children(model.system, "assemblyContexts__ComposedStructure")):
        if ident(el) == victim:
            model.system.remove(el)
    for el in list(children(model.system, "connectors__ComposedStructure")):
        ends = {
            href_id(el.get("providingAssemblyContext_AssemblyConnector")),
            href_id(el.get("requiringAssemblyContext_AssemblyConnector")),
        }
        if victim in ends:
            removed.append(ident(el) or "")
            model.system.remove(el)
    for el in list(children(model.allocation, "allocationContexts_Allocation")):
        if href_id(el.get("assemblyContext_AllocationContext")) == victim:
            removed.append(ident(el) or "")
            model.allocation.remove(el)
    members.remove(victim)
    still = [
        el
        for el in children(model.allocation, "allocationContexts_Allocation")
        if href_id(el.get("resourceContainer_AllocationContext")) == container
    ]
    if not still and container != unit_container:
        for el in list(children(model.environment, "resourceContainer_ResourceEnvironment")):
            if ident(el) == container:
                model.environment.remove(el)
        removed.append(container)
        tokens = (link.get("connectedResourceContainers_LinkingResource") or "").split()
        kept = [tok for tok in tokens if href_id(tok) != container]
        link.set("connectedResourceContainers_LinkingResource", " ".join(kept))
    return "replica-scale-in", removed


class Refusal(Exception):
    pass


def pattern_id(group: ET.Element) -> str:
    app = next((el for el in group if local(el.tag) == "patternApplication"), None)
    if app is None:
        return ""
    definition = app.get("definition") or ""
    fragment = definition.rsplit("#", 1)[-1]
    if fragment in PATTERN_BY_DEFINITION:
        return PATTERN_BY_DEFINITION[fragment]
    if fragment.startswith("elasticity.pcm."):
        return fragment
    tokens = " ".join((filling.get("role") or "") for filling in children(app, "roleFillings"))
    if "_rt_infra" in tokens or "infraPool" in tokens:
        return "elasticity.pcm.infraPool"
    if "_rt_cc" in tokens or "competingConsumer" in tokens:
        return "elasticity.pcm.competingConsumer"
    if "_rt_replica" in tokens or "assemblyReplica" in tokens or "unit" in tokens:
        return "elasticity.pcm.assemblyReplica"
    return ""


def image_containers(model: Model, unit_container: str, link: ET.Element) -> list[str]:
    ids = [href_id(tok) for tok in (link.get("connectedResourceContainers_LinkingResource") or "").split()]
    pool = [cid for cid in ids if cid == unit_container or _suffix_index(cid, unit_container, "_i") is not None]
    if unit_container not in pool:
        pool.insert(0, unit_container)
    return pool


def assemblies_on(model: Model, container_id: str) -> list[str]:
    found = []
    for el in children(model.allocation, "allocationContexts_Allocation"):
        if href_id(el.get("resourceContainer_AllocationContext")) == container_id:
            aid = href_id(el.get("assemblyContext_AllocationContext"))
            if aid:
                found.append(aid)
    return found


def scale_out_infra(model: Model, unit_container: str, link: ET.Element) -> tuple[str, list[str]]:
    seen = [
        _suffix_index(ident(c) or "", unit_container, "_i") or 0
        for c in children(model.environment, "resourceContainer_ResourceEnvironment")
    ]
    index = max(seen, default=0) + 1
    # Image clones use _i so they are not mistaken for replica clones (_r).
    suffix = f"_i{index}"
    clone = copy.deepcopy(model.container(unit_container))
    retag_ids(clone, suffix)
    model.environment.append(clone)
    dest = ident(clone) or ""
    created = [dest]
    existing = link.get("connectedResourceContainers_LinkingResource") or ""
    example = existing.split()[0] if existing.split() else unit_container
    link.set("connectedResourceContainers_LinkingResource", (existing + " " + style_like(example, dest)).strip())
    hosted = assemblies_on(model, unit_container)
    mapping: dict[str, str] = {}
    for aid in hosted:
        asm = copy.deepcopy(model.assembly(aid))
        new_id = f"{aid}{suffix}"
        asm.set("id", new_id)
        name = model.assembly(aid).get("entityName")
        if name:
            asm.set("entityName", f"{name}{suffix}")
        model.system.append(asm)
        mapping[aid] = new_id
        created.append(new_id)
        sample = model.allocations_of(aid)[0]
        alloc = ET.Element("allocationContexts_Allocation")
        alloc.set("id", f"_alloc_{new_id}")
        alloc.set(
            "assemblyContext_AllocationContext",
            style_like(sample.get("assemblyContext_AllocationContext"), new_id),
        )
        alloc.set(
            "resourceContainer_AllocationContext",
            style_like(sample.get("resourceContainer_AllocationContext"), dest),
        )
        model.allocation.append(alloc)
        created.append(ident(alloc) or "")
    for connector in list(children(model.system, "connectors__ComposedStructure")):
        prov = href_id(connector.get("providingAssemblyContext_AssemblyConnector"))
        req = href_id(connector.get("requiringAssemblyContext_AssemblyConnector"))
        if prov not in mapping and req not in mapping:
            continue
        cloned = copy.deepcopy(connector)
        cloned.set("id", f"{ident(connector)}{suffix}")
        if connector.get("entityName"):
            cloned.set("entityName", f"{connector.get('entityName')}{suffix}")
        if prov in mapping:
            cloned.set(
                "providingAssemblyContext_AssemblyConnector",
                style_like(connector.get("providingAssemblyContext_AssemblyConnector"), mapping[prov]),
            )
        if req in mapping:
            cloned.set(
                "requiringAssemblyContext_AssemblyConnector",
                style_like(connector.get("requiringAssemblyContext_AssemblyConnector"), mapping[req]),
            )
        model.system.append(cloned)
        created.append(ident(cloned) or "")
    return "infra-scale-out", created


def scale_in_infra(model: Model, unit_container: str, link: ET.Element) -> tuple[str, list[str]]:
    clones = [
        cid
        for cid in image_containers(model, unit_container, link)
        if cid != unit_container
    ]
    if not clones:
        raise Refusal("the unit container is not removed")
    victim = max(clones, key=lambda cid: _suffix_index(cid, unit_container, "_i") or -1)
    removed: list[str] = []
    hosted = assemblies_on(model, victim)
    hosted_set = set(hosted)
    for aid in hosted:
        for el in list(children(model.system, "assemblyContexts__ComposedStructure")):
            if ident(el) == aid:
                model.system.remove(el)
        removed.append(aid)
        for el in list(children(model.allocation, "allocationContexts_Allocation")):
            if href_id(el.get("assemblyContext_AllocationContext")) == aid:
                removed.append(ident(el) or "")
                model.allocation.remove(el)
    for el in list(children(model.system, "connectors__ComposedStructure")):
        ends = {
            href_id(el.get("providingAssemblyContext_AssemblyConnector")),
            href_id(el.get("requiringAssemblyContext_AssemblyConnector")),
        }
        if ends & hosted_set:
            removed.append(ident(el) or "")
            model.system.remove(el)
    for el in list(children(model.environment, "resourceContainer_ResourceEnvironment")):
        if ident(el) == victim:
            model.environment.remove(el)
    removed.append(victim)
    tokens = (link.get("connectedResourceContainers_LinkingResource") or "").split()
    link.set("connectedResourceContainers_LinkingResource", " ".join(tok for tok in tokens if href_id(tok) != victim))
    return "infra-scale-in", removed


def enact_bounded(direction: int, count: int, minimum: int | None, maximum: int | None) -> bool:
    if direction > 0 and maximum is not None and count + 1 > maximum:
        return False
    if direction < 0 and minimum is not None and count - 1 < minimum:
        return False
    return True


def enact_assembly(
    model: Model, group: ET.Element, delta: int, per_host: int | None, partner_role: str, rule_prefix: str
) -> dict:
    unit_ref = role_ref(group, "unit")
    if not unit_ref:
        return _report(False, "refused", 0, "the replica group has no unit assembly", [], [])
    unit_id = href_id(unit_ref) or ""
    balancer_ref = role_ref(group, partner_role)
    balancer_id = href_id(balancer_ref) if balancer_ref else None
    unit_container = model.container_of(unit_id)
    infra_link = None
    arch = next(el for el in model.viewpoint if local(el.tag) == "scalableArchitecture")
    for other in children(arch, "groups"):
        if other.get("cardinalitySemantics") != "INFRASTRUCTURE_POOL":
            continue
        container_ref = role_ref(other, "unit")
        if href_id(container_ref) == unit_container:
            infra_link = href_id(role_ref(other, "linkingResource"))
            break
    link = model.linking_for(unit_container, infra_link)
    density = per_host if per_host is not None else derive_per_host(model, unit_container)
    minimum, maximum = size_bounds(group)
    pool = model.pool_containers(unit_container, link)
    component = model.assembly(unit_id).get("encapsulatedComponent__AssemblyContext") or ""
    members = model.group_members(unit_id, component, set(pool), balancer_id)
    created: list[str] = []
    removed: list[str] = []
    rules: list[str] = []
    steps = 0
    if delta == 0:
        return _report(False, "refused", 0, "delta is 0", [], [])
    direction = 1 if delta > 0 else -1
    for _ in range(abs(delta)):
        if direction > 0 and maximum is not None and len(members) + 1 > maximum:
            break
        if direction < 0 and minimum is not None and len(members) - 1 < minimum:
            break
        if direction > 0:
            try:
                rule, made = scale_out(model, unit_id, balancer_id, unit_container, link, density, pool, members)
            except Refusal as exc:
                if steps == 0:
                    return _report(False, "refused", 0, str(exc), [], [])
                break
            rules.append(rule)
            created.extend(made)
        else:
            try:
                rule, gone = scale_in(model, unit_id, unit_container, link, members)
            except Refusal as exc:
                if steps == 0:
                    return _report(False, "refused", 0, str(exc), [], [])
                break
            rules.append(rule)
            removed.extend(gone)
        steps += 1
    if steps == 0:
        limit = "maximum" if direction > 0 else "minimum"
        return _report(False, "refused", 0, f"the size {limit} refuses the step", [], [])
    rule = rules[-1] if len(set(rules)) == 1 else f"{rule_prefix}-mixed"
    if rule_prefix != "replica":
        rule = rule.replace("replica-", f"{rule_prefix}-")
    return _report(True, rule, steps, "", created, removed)


def enact_infra(model: Model, group: ET.Element, delta: int) -> dict:
    unit_ref = role_ref(group, "unit")
    if not unit_ref:
        return _report(False, "refused", 0, "the infrastructure group has no unit container", [], [])
    unit_container = href_id(unit_ref) or ""
    try:
        link = model.linking_for(unit_container, href_id(role_ref(group, "linkingResource")))
        model.container(unit_container)
    except KeyError as exc:
        return _report(False, "refused", 0, str(exc), [], [])
    minimum, maximum = size_bounds(group)
    pool = image_containers(model, unit_container, link)
    if delta == 0:
        return _report(False, "refused", 0, "delta is 0", [], [])
    direction = 1 if delta > 0 else -1
    created: list[str] = []
    removed: list[str] = []
    rules: list[str] = []
    steps = 0
    for _ in range(abs(delta)):
        if not enact_bounded(direction, len(pool), minimum, maximum):
            break
        if direction > 0:
            rule, made = scale_out_infra(model, unit_container, link)
            pool.append(made[0])
            rules.append(rule)
            created.extend(made)
        else:
            try:
                rule, gone = scale_in_infra(model, unit_container, link)
            except Refusal as exc:
                if steps == 0:
                    return _report(False, "refused", 0, str(exc), [], [])
                break
            victim = gone[-1]
            if victim in pool:
                pool.remove(victim)
            rules.append(rule)
            removed.extend(gone)
        steps += 1
    if steps == 0:
        limit = "maximum" if direction > 0 else "minimum"
        return _report(False, "refused", 0, f"the size {limit} refuses the step", [], [])
    rule = rules[-1] if len(set(rules)) == 1 else "infra-mixed"
    return _report(True, rule, steps, "", created, removed)


def enact(model: Model, policy_id: str, delta: int, per_host: int | None) -> dict:
    try:
        policy = find_policy(model.viewpoint, policy_id)
    except KeyError:
        raise SystemExit(f"no policy {policy_id}")
    group = group_of(policy, model.viewpoint)
    pid = pattern_id(group)
    expected = EXPECTED_CARDINALITY.get(pid)
    if not expected:
        return _report(False, "refused", 0, f"pattern {pid or 'unknown'} has no enactment", [], [])
    kind = group.get("cardinalitySemantics")
    if kind and kind != expected:
        return _report(
            False,
            "refused",
            0,
            f"cardinality {kind} does not match {pid}",
            [],
            [],
        )
    if pid == "elasticity.pcm.infraPool":
        return enact_infra(model, group, delta)
    partner = "loadBalancer" if pid == "elasticity.pcm.assemblyReplica" else "broker"
    prefix = "replica" if pid == "elasticity.pcm.assemblyReplica" else "consumer"
    return enact_assembly(model, group, delta, per_host, partner, prefix)


def _report(applied: bool, rule: str, steps: int, reason: str, created: list[str], removed: list[str]) -> dict:
    return {
        "applied": applied,
        "rule": rule,
        "steps": steps,
        "reason": reason,
        "createdIds": created,
        "removedIds": removed,
    }


def write_outputs(model: Model, out: Path, repository: Path | None) -> None:
    out.mkdir(parents=True, exist_ok=True)
    _write(model.system, out / model.system_path.name)
    _write(model.allocation, out / model.allocation_path.name)
    _write(model.environment, out / model.environment_path.name)
    shutil.copy(model.viewpoint_path, out / model.viewpoint_path.name)
    if repository:
        shutil.copy(repository, out / repository.name)


def _write(root: ET.Element, path: Path) -> None:
    ET.register_namespace("xmi", "http://www.omg.org/XMI")
    ET.register_namespace("xsi", XSI)
    ET.register_namespace("system", "http://palladiosimulator.org/PalladioComponentModel/System/5.2")
    ET.register_namespace("allocation", "http://palladiosimulator.org/PalladioComponentModel/Allocation/5.2")
    ET.register_namespace("resourceenvironment", "http://palladiosimulator.org/PalladioComponentModel/ResourceEnvironment/5.2")
    ET.register_namespace("composition", "http://palladiosimulator.org/PalladioComponentModel/Core/Composition/5.2")
    tree = ET.ElementTree(root)
    ET.indent(tree, space="  ")
    tree.write(path, encoding="utf-8", xml_declaration=True)


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description="Enact one elasticity policy against a Palladio model.")
    parser.add_argument("--system", type=Path, required=True)
    parser.add_argument("--allocation", type=Path, required=True)
    parser.add_argument("--resource-environment", type=Path, required=True)
    parser.add_argument("--viewpoint", type=Path, required=True)
    parser.add_argument("--repository", type=Path)
    parser.add_argument("--policy", required=True)
    parser.add_argument("--delta", type=int, required=True)
    parser.add_argument("--per-host", type=int)
    parser.add_argument("--out", type=Path, required=True)
    args = parser.parse_args(argv)
    model = Model(args.system, args.allocation, args.resource_environment, args.viewpoint)
    report = enact(model, args.policy, args.delta, args.per_host)
    if report["applied"]:
        write_outputs(model, args.out, args.repository)
    else:
        # Still publish the unchanged views so a refusal is a loadable model.
        fresh = Model(args.system, args.allocation, args.resource_environment, args.viewpoint)
        write_outputs(fresh, args.out, args.repository)
    json.dump(report, sys.stdout, indent=2)
    sys.stdout.write("\n")
    return 0 if report["applied"] else 2


if __name__ == "__main__":
    try:
        raise SystemExit(main())
    except BrokenPipeError:
        raise SystemExit(0)
