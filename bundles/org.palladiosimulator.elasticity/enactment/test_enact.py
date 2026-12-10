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


def run(delta, per_host=None, policy="_pol_pay", src=FIXTURE):
    out = Path(tempfile.mkdtemp())
    cmd = [
        sys.executable,
        str(ENACT),
        "--system",
        str(src / "payment.system"),
        "--allocation",
        str(src / "payment.allocation"),
        "--resource-environment",
        str(src / "payment.resourceenvironment"),
        "--viewpoint",
        str(src / "payment.elasticity"),
        "--repository",
        str(src / "payment.repository"),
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

    def test_infrastructure_policy_is_refused(self):
        code, report, _out = run(1, policy="_pol_app")
        self.assertEqual(code, 2)
        self.assertIn("not in the first semantic", report["reason"])


if __name__ == "__main__":
    unittest.main()
