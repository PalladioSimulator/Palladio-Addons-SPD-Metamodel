#!/usr/bin/env python3
"""
Validate Elasticity.ecore, pattern catalog + sidecars, and .elasticity instances.

Checks (no Eclipse required):
  1. Elasticity.ecore declares thin catalog/application EClasses (no Hint*)
  2. Shipped PatternCatalog has well-known PatternDefinitions + specRef files
  3. Instances use patternApplication → definition + RoleFillings
  4. Required roles filled; no legacy binding / enactmentHints

Exit code 0 = all ok.
"""

from __future__ import annotations

import argparse
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
ECORE = ROOT / "model" / "Elasticity.ecore"
CATALOG = ROOT / "catalog" / "pcm-well-known.elasticitycatalog"
SPECS = ROOT / "catalog" / "specs"
EXAMPLES = ROOT / "examples" / "after-elasticity"

REQUIRED_NS = {
    "http://palladiosimulator.org/Elasticity/2.0",
    "http://palladiosimulator.org/Elasticity/Scalable/2.0",
    "http://palladiosimulator.org/Elasticity/Policies/2.0",
}

REQUIRED_ECLASSES = {
    "ElasticityViewpoint",
    "ScalableGroup",
    "PatternCatalog",
    "PatternDefinition",
    "RoleType",
    "PatternApplication",
    "RoleFilling",
    "ElasticityPolicy",
    "DecisionProcedure",
    "ReactiveRuleProcedure",
    "LearningProcedure",
    "ObservationSpec",
    "StepAction",
    "FuzzyQLearning",
}

FORBIDDEN_ECLASSES = {
    "HintKindDefinition",
    "HintApplication",
    "ArchitecturalBinding",
    "BindingRole",
    "EnactmentHint",
}

WELL_KNOWN_PATTERN_IDS = {
    "elasticity.pcm.infraPool",
    "elasticity.pcm.assemblyReplica",
    "elasticity.pcm.competingConsumer",
}


def local(tag: str) -> str:
    return tag.rsplit("}", 1)[-1] if "}" in tag else tag.split(":")[-1]


def fragment(href: str | None) -> str:
    if not href:
        return ""
    return href.rsplit("#", 1)[-1] if "#" in href else href


def load_catalog(path: Path) -> dict[str, dict]:
    root = ET.parse(path).getroot()
    defs: dict[str, dict] = {}
    for d in root:
        if local(d.tag) != "definitions":
            continue
        did = d.get("{http://www.omg.org/XMI}id") or d.get("id") or ""
        required: list[str] = []
        role_ids: set[str] = set()
        role_name_by_id: dict[str, str] = {}
        for child in d:
            if local(child.tag) != "roles":
                continue
            cid = child.get("{http://www.omg.org/XMI}id") or child.get("id") or ""
            role_ids.add(cid)
            role_name_by_id[cid] = child.get("name") or ""
            if child.get("required", "true") != "false":
                required.append(cid)
        defs[did] = {
            "patternId": d.get("patternId") or "",
            "specRef": d.get("specRef") or "",
            "required_roles": required,
            "role_ids": role_ids,
            "role_name_by_id": role_name_by_id,
        }
    return defs


def load_catalog_from_element(catalog_el: ET.Element) -> dict[str, dict]:
    defs: dict[str, dict] = {}
    for d in catalog_el:
        if local(d.tag) != "definitions":
            continue
        did = d.get("{http://www.omg.org/XMI}id") or d.get("id") or ""
        required: list[str] = []
        role_ids: set[str] = set()
        role_name_by_id: dict[str, str] = {}
        for child in d:
            if local(child.tag) != "roles":
                continue
            cid = child.get("{http://www.omg.org/XMI}id") or child.get("id") or ""
            role_ids.add(cid)
            role_name_by_id[cid] = child.get("name") or ""
            if child.get("required", "true") != "false":
                required.append(cid)
        defs[did] = {
            "patternId": d.get("patternId") or "",
            "specRef": d.get("specRef") or "",
            "required_roles": required,
            "role_ids": role_ids,
            "role_name_by_id": role_name_by_id,
        }
    return defs


def validate_ecore(path: Path) -> list[str]:
    errors: list[str] = []
    try:
        root = ET.parse(path).getroot()
    except ET.ParseError as e:
        return [f"Ecore XML parse error: {e}"]
    if local(root.tag) != "EPackage":
        errors.append(f"Root is not EPackage: {root.tag}")
    if root.get("nsURI", "") != "http://palladiosimulator.org/Elasticity/2.0":
        errors.append(f"Unexpected root nsURI: {root.get('nsURI')}")
    names: set[str] = set()
    for el in root.iter():
        tag = local(el.tag)
        xt = el.get("{http://www.w3.org/2001/XMLSchema-instance}type") or el.get("xsi:type") or ""
        if tag in ("EClass", "eClassifiers") and el.get("name"):
            if tag == "EClass" or "EClass" in xt:
                names.add(el.get("name"))  # type: ignore
    missing = REQUIRED_ECLASSES - names
    if missing:
        errors.append(f"Missing EClasses: {sorted(missing)}")
    legacy = FORBIDDEN_ECLASSES & names
    if legacy:
        errors.append(f"Legacy/forbidden EClasses should be removed: {sorted(legacy)}")
    if len(names) < 20:
        errors.append(f"Suspiciously few EClasses ({len(names)})")
    return errors


def validate_catalog(path: Path) -> tuple[list[str], dict[str, dict]]:
    errors: list[str] = []
    if not path.exists():
        return [f"Missing catalog: {path}"], {}
    try:
        defs = load_catalog(path)
    except ET.ParseError as e:
        return [f"Catalog XML parse error: {e}"], {}
    found_ids = {info["patternId"] for info in defs.values()}
    missing = WELL_KNOWN_PATTERN_IDS - found_ids
    if missing:
        errors.append(f"Catalog missing patternIds: {sorted(missing)}")
    for did, info in defs.items():
        if "unit" not in info["role_name_by_id"].values():
            errors.append(f"Catalog definition {did} ({info['patternId']}) missing role 'unit'")
        spec = info.get("specRef") or ""
        if not spec:
            errors.append(f"Catalog definition {did} missing specRef")
        else:
            spec_path = (path.parent / spec).resolve()
            if not spec_path.is_file():
                errors.append(f"Missing pattern spec for {did}: {spec_path}")
    return errors, defs


def validate_instance(path: Path, catalog_defs: dict[str, dict]) -> list[str]:
    errors: list[str] = []
    try:
        root = ET.parse(path).getroot()
    except ET.ParseError as e:
        return [f"{path.name}: XML parse error: {e}"]

    if local(root.tag) != "ElasticityViewpoint":
        errors.append(f"{path.name}: root must be ElasticityViewpoint, got {local(root.tag)}")
        return errors

    text = path.read_text(encoding="utf-8")
    for ns in REQUIRED_NS:
        if ns not in text:
            errors.append(f"{path.name}: missing namespace {ns}")
    if "enactmentHints" in text:
        errors.append(f"{path.name}: legacy enactmentHints present; fold into RoleFillings")

    groups = [c for c in root.iter() if local(c.tag) == "groups"]
    policies = [c for c in root.iter() if local(c.tag) == "policies" and c.get("target")]
    if not groups:
        sa = next((c for c in root if local(c.tag) == "scalableArchitecture"), None)
        if sa is not None:
            groups = [c for c in sa if local(c.tag) == "groups"]
    if not groups:
        errors.append(f"{path.name}: no ScalableGroup (groups)")
    if not policies:
        ps = next((c for c in root if local(c.tag) == "policySet"), None)
        if ps is not None:
            policies = [c for c in ps if local(c.tag) == "policies"]
    if not policies:
        errors.append(f"{path.name}: no ElasticityPolicy")

    for g in groups:
        if any(local(c.tag) == "binding" for c in g):
            errors.append(
                f"{path.name}: group {g.get('id')} uses legacy <binding>; use patternApplication"
            )
        apps = [c for c in g if local(c.tag) == "patternApplication"]
        if not apps:
            errors.append(f"{path.name}: group {g.get('id')} missing patternApplication")
            continue
        app = apps[0]
        def_frag = fragment(app.get("definition"))
        if not def_frag:
            errors.append(f"{path.name}: group {g.get('id')} patternApplication missing definition")
            continue
        info = catalog_defs.get(def_frag)
        if info is None:
            local_cat = next((c for c in root if local(c.tag) == "localCatalog"), None)
            if local_cat is not None:
                info = load_catalog_from_element(local_cat).get(def_frag)
        if info is None:
            errors.append(
                f"{path.name}: group {g.get('id')} unknown PatternDefinition #{def_frag}"
            )
            continue

        filled_roles: set[str] = set()
        for f in app:
            if local(f.tag) != "roleFillings":
                continue
            if not f.get("elementRef"):
                errors.append(f"{path.name}: group {g.get('id')} RoleFilling missing elementRef")
            role_frag = fragment(f.get("role"))
            if not role_frag:
                errors.append(f"{path.name}: group {g.get('id')} RoleFilling missing role")
                continue
            if role_frag not in info["role_ids"]:
                errors.append(
                    f"{path.name}: group {g.get('id')} RoleFilling role #{role_frag} "
                    f"not owned by definition #{def_frag}"
                )
            filled_roles.add(role_frag)
        for req in info["required_roles"]:
            if req not in filled_roles:
                rname = info["role_name_by_id"].get(req, req)
                errors.append(
                    f"{path.name}: group {g.get('id')} missing required role filling '{rname}'"
                )

    for p in policies:
        if not p.get("target"):
            errors.append(f"{path.name}: policy {p.get('id')} missing target")
        decisions = [c for c in p if local(c.tag) == "decision"]
        if not decisions:
            errors.append(f"{path.name}: policy {p.get('id')} missing decision")
            continue
        d = decisions[0]
        dtype = (d.get("{http://www.w3.org/2001/XMLSchema-instance}type") or d.get("xsi:type") or "")
        if "LearningProcedure" in dtype:
            if not any(local(c.tag) == "observations" for c in d):
                errors.append(f"{path.name}: LearningProcedure without observations")
            if not any(local(c.tag) == "actionSpace" for c in d):
                errors.append(f"{path.name}: LearningProcedure without actionSpace")
            if not any(local(c.tag) == "reward" for c in d):
                errors.append(f"{path.name}: LearningProcedure without reward")
            if not any(local(c.tag) == "algorithm" for c in d):
                errors.append(f"{path.name}: LearningProcedure without algorithm")
        if "ReactiveRuleProcedure" in dtype:
            if not any(local(c.tag) == "trigger" for c in d):
                errors.append(f"{path.name}: ReactiveRuleProcedure without trigger")
            if not any(local(c.tag) == "effect" for c in d):
                errors.append(f"{path.name}: ReactiveRuleProcedure without effect")

    for el in root.iter():
        xt = el.get("{http://www.w3.org/2001/XMLSchema-instance}type") or el.get("xsi:type") or ""
        if xt.endswith(":StepAction") or xt == "StepAction":
            try:
                if int(el.get("stepValue", "0")) == 0:
                    errors.append(f"{path.name}: StepAction stepValue must be non-zero")
            except ValueError:
                errors.append(f"{path.name}: StepAction stepValue not an int")

    return errors


def main() -> int:
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("paths", nargs="*", type=Path, help="Extra .elasticity files to validate")
    args = ap.parse_args()

    all_errors: list[str] = []
    print(f"Validating ecore: {ECORE}")
    all_errors.extend(validate_ecore(ECORE))

    print(f"Validating catalog: {CATALOG}")
    cat_errors, catalog_defs = validate_catalog(CATALOG)
    all_errors.extend(cat_errors)

    instances = list(EXAMPLES.glob("*.elasticity")) + list(args.paths)
    for inst in instances:
        print(f"Validating instance: {inst}")
        all_errors.extend(validate_instance(inst, catalog_defs))

    if all_errors:
        print("\nFAILED:")
        for e in all_errors:
            print(f"  - {e}")
        return 1
    print("\nOK: Elasticity.ecore, catalog+specs, and instances passed structural validation.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
