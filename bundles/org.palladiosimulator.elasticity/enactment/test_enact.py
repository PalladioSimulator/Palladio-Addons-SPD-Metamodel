#!/usr/bin/env python3
"""Structural checks for the first replica semantic."""

import json
import subprocess
import sys
import tempfile
import unittest
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parent
FIXTURE = ROOT / "fixtures" / "payment"
ENACT = ROOT / "enact.py"


def run(delta, per_host=None, policy="_pol_pay", src=FIXTURE, stem="payment"):
    out = Path(tempfile.mkdtemp())
    cmd = [
        sys.executable,
        str(ENACT),
        "--system",
        str(src / f"{stem}.system"),
        "--allocation",
        str(src / f"{stem}.allocation"),
        "--resource-environment",
        str(src / f"{stem}.resourceenvironment"),
        "--viewpoint",
        str(src / f"{stem}.elasticity"),
        "--repository",
        str(src / f"{stem}.repository"),
        "--policy",
        policy,
        "--delta",
        str(delta),
        "--out",
        str(out),
    ]
    if per_host is not None:
        cmd.extend(["--per-host", str(per_host)])
    completed = subprocess.run(cmd, check=False, capture_output=True, text=True)
    report = json.loads(completed.stdout)
    return completed.returncode, report, out


def ids(path, name):
    root = ET.parse(path).getroot()
    return [el.get("id") for el in root if el.tag.rsplit("}", 1)[-1] == name]


class EnactmentTests(unittest.TestCase):
    def test_scale_out_adds_a_placed_replica_and_a_server(self):
        code, report, out = run(1)
        self.assertEqual(code, 0)
        self.assertEqual(report["rule"], "replica-without-room")
        self.assertEqual(report["steps"], 1)
        self.assertIn("_asm_pay_r1", ids(out / "payment.system", "assemblyContexts__ComposedStructure"))
        self.assertIn("_rc_app_r1", ids(out / "payment.resourceenvironment", "resourceContainer_ResourceEnvironment"))
        allocs = [
            el
            for el in ET.parse(out / "payment.allocation").getroot()
            if el.tag == "allocationContexts_Allocation"
        ]
        placed = [
            el
            for el in allocs
            if el.get("assemblyContext_AllocationContext", "").endswith("_asm_pay_r1")
            and el.get("resourceContainer_AllocationContext", "").endswith("_rc_app_r1")
        ]
        self.assertEqual(len(placed), 1)
        link = next(
            el
            for el in ET.parse(out / "payment.resourceenvironment").getroot()
            if el.tag == "linkingResources__ResourceEnvironment"
        )
        self.assertIn("_rc_app_r1", link.get("connectedResourceContainers_LinkingResource"))
        self.assertIn("_asm_lb", ids(out / "payment.system", "assemblyContexts__ComposedStructure"))
        self.assertTrue((out / "payment.repository").exists())

    def test_scale_in_restores_the_unit(self):
        _, _, grown = run(1)
        code, report, out = run(-1, src=grown)
        self.assertEqual(code, 0)
        self.assertEqual(report["rule"], "replica-scale-in")
        self.assertEqual(ids(out / "payment.system", "assemblyContexts__ComposedStructure"), ["_asm_lb", "_asm_pay"])
        self.assertEqual(
            ids(out / "payment.resourceenvironment", "resourceContainer_ResourceEnvironment"),
            ["_rc_app"],
        )

    def test_spare_capacity_does_not_add_a_server(self):
        code, report, out = run(1, per_host=2)
        self.assertEqual(code, 0)
        self.assertEqual(report["rule"], "replica-with-room")
        self.assertEqual(
            ids(out / "payment.resourceenvironment", "resourceContainer_ResourceEnvironment"),
            ["_rc_app"],
        )
        allocs = [
            el
            for el in ET.parse(out / "payment.allocation").getroot()
            if el.tag == "allocationContexts_Allocation"
            and el.get("assemblyContext_AllocationContext", "").endswith("_asm_pay_r1")
        ]
        self.assertEqual(allocs[0].get("resourceContainer_AllocationContext"), "payment.resourceenvironment#_rc_app")

    def test_size_bound_stops_further_steps(self):
        code, report, out = run(5)
        self.assertEqual(code, 0)
        self.assertEqual(report["steps"], 2)
        assemblies = ids(out / "payment.system", "assemblyContexts__ComposedStructure")
        self.assertEqual(len([a for a in assemblies if a.startswith("_asm_pay")]), 3)

    def test_scale_in_below_the_minimum_is_refused(self):
        code, report, _out = run(-1)
        self.assertEqual(code, 2)
        self.assertFalse(report["applied"])
        self.assertIn("minimum", report["reason"])

    def test_infrastructure_scale_out_clones_the_image(self):
        code, report, out = run(1, policy="_pol_app")
        self.assertEqual(code, 0, report)
        self.assertEqual(report["rule"], "infra-scale-out")
        self.assertIn("_rc_app_i1", ids(out / "payment.resourceenvironment", "resourceContainer_ResourceEnvironment"))
        assemblies = ids(out / "payment.system", "assemblyContexts__ComposedStructure")
        self.assertIn("_asm_lb", assemblies)
        self.assertIn("_asm_pay", assemblies)
        self.assertIn("_asm_lb_i1", assemblies)
        self.assertIn("_asm_pay_i1", assemblies)
        self.assertIn("_conn_pay_i1", assemblies and ids(out / "payment.system", "connectors__ComposedStructure"))
        link = next(
            el
            for el in ET.parse(out / "payment.resourceenvironment").getroot()
            if el.tag == "linkingResources__ResourceEnvironment"
        )
        self.assertIn("_rc_app_i1", link.get("connectedResourceContainers_LinkingResource"))

    def test_infrastructure_scale_in_removes_only_the_image(self):
        _, _, grown = run(1, policy="_pol_app")
        code, report, out = run(-1, policy="_pol_app", src=grown)
        self.assertEqual(code, 0, report)
        self.assertEqual(report["rule"], "infra-scale-in")
        self.assertEqual(ids(out / "payment.system", "assemblyContexts__ComposedStructure"), ["_asm_lb", "_asm_pay"])
        self.assertEqual(
            ids(out / "payment.resourceenvironment", "resourceContainer_ResourceEnvironment"),
            ["_rc_app"],
        )

    def test_infrastructure_scale_in_of_the_unit_is_refused(self):
        code, report, _out = run(-1, policy="_pol_app")
        self.assertEqual(code, 2)
        self.assertIn("unit container", report["reason"])

    def test_cardinality_that_contradicts_the_pattern_is_refused(self):
        src = Path(tempfile.mkdtemp())
        for item in FIXTURE.iterdir():
            (src / item.name).write_bytes(item.read_bytes())
        viewpoint = (src / "payment.elasticity").read_text(encoding="utf-8")
        viewpoint = viewpoint.replace(
            'id="_tg_pay" entityName="PaymentService" cardinalitySemantics="HOMOGENEOUS_REPLICA"',
            'id="_tg_pay" entityName="PaymentService" cardinalitySemantics="INFRASTRUCTURE_POOL"',
        )
        (src / "payment.elasticity").write_text(viewpoint, encoding="utf-8")
        code, report, _out = run(1, src=src)
        self.assertEqual(code, 2)
        self.assertIn("does not match", report["reason"])

    def test_consumer_scale_out_adds_a_worker_and_not_the_queue(self):
        workers = ROOT / "fixtures" / "workers"
        before = (workers / "workers.repository").read_bytes()
        code, report, out = run(1, policy="_pol_work", src=workers, stem="workers")
        self.assertEqual(code, 0, report)
        self.assertEqual(report["rule"], "consumer-without-room")
        assemblies = ids(out / "workers.system", "assemblyContexts__ComposedStructure")
        self.assertIn("_asm_broker", assemblies)
        self.assertIn("_asm_worker", assemblies)
        self.assertIn("_asm_worker_r1", assemblies)
        self.assertNotIn("_queue", assemblies)
        self.assertEqual((out / "workers.repository").read_bytes(), before)

    def test_consumer_with_room_stays_on_the_host(self):
        workers = ROOT / "fixtures" / "workers"
        code, report, out = run(1, per_host=2, policy="_pol_work", src=workers, stem="workers")
        self.assertEqual(code, 0, report)
        self.assertEqual(report["rule"], "consumer-with-room")
        self.assertEqual(
            ids(out / "workers.resourceenvironment", "resourceContainer_ResourceEnvironment"),
            ["_rc_host"],
        )

    def test_java_bridge_matches_python_ids(self):
        classes = Path(tempfile.mkdtemp())
        src = ROOT.parent / "src" / "org" / "palladiosimulator" / "elasticity" / "enactment"
        compiled = subprocess.run(
            [
                "javac",
                "-d",
                str(classes),
                str(src / "EnactmentReport.java"),
                str(src / "EnactmentBridge.java"),
            ],
            check=False,
            capture_output=True,
            text=True,
        )
        self.assertEqual(compiled.returncode, 0, compiled.stderr)
        cases = [
            (1, "_pol_pay", FIXTURE, "payment"),
            (1, "_pol_app", FIXTURE, "payment"),
            (-1, "_pol_pay", FIXTURE, "payment"),
            (1, "_pol_work", ROOT / "fixtures" / "workers", "workers"),
        ]
        for delta, policy, folder, stem in cases:
            _code, report, _out = run(delta, policy=policy, src=folder, stem=stem)
            completed = subprocess.run(
                [
                    "java",
                    "-cp",
                    str(classes),
                    "org.palladiosimulator.elasticity.enactment.EnactmentBridge",
                    sys.executable,
                    str(ENACT),
                    str(folder / f"{stem}.system"),
                    str(folder / f"{stem}.allocation"),
                    str(folder / f"{stem}.resourceenvironment"),
                    str(folder / f"{stem}.elasticity"),
                    policy,
                    str(delta),
                    str(Path(tempfile.mkdtemp())),
                ],
                check=False,
                capture_output=True,
                text=True,
            )
            self.assertEqual(completed.returncode, 0, completed.stderr + completed.stdout)
            applied, rule, created, removed = completed.stdout.splitlines()
            self.assertEqual(applied, str(report["applied"]).lower(), policy)
            self.assertEqual(rule, report["rule"], policy)
            self.assertEqual([item for item in created.split(",") if item], report["createdIds"], policy)
            self.assertEqual([item for item in removed.split(",") if item], report["removedIds"], policy)


if __name__ == "__main__":
    unittest.main()
