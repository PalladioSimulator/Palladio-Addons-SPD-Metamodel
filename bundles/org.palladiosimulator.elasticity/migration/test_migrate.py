#!/usr/bin/env python3
"""Forward transformation from SPD 1.0 instances to Elasticity 2.0."""

import sys
import unittest
import xml.etree.ElementTree as ET
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path.insert(0, str(HERE))
sys.path.insert(0, str(HERE.parent))

from migrate_spd_to_elasticity import migrate_file  # noqa: E402
from validate_elasticity import CATALOG, load_catalog, validate_instance  # noqa: E402

SHOP = HERE / "fixtures" / "shop"
INSTANCES = HERE.parent.parent / "org.palladiosimulator.spd" / "spd-instances" / "antinomical-examples"


def pcm():
    return {
        "system": ET.parse(SHOP / "shop.system").getroot(),
        "system_path": SHOP / "shop.system",
        "environment": ET.parse(SHOP / "shop.resourceenvironment").getroot(),
        "environment_path": SHOP / "shop.resourceenvironment",
        "repository": ET.parse(SHOP / "shop.repository").getroot(),
        "repository_path": SHOP / "shop.repository",
    }


class MigrationTests(unittest.TestCase):
    def test_shop_maps_patterns_roles_and_composed_triggers(self):
        text = migrate_file(SHOP / "shop.spd", pcm())
        self.assertNotIn("migrationNote", text)
        self.assertNotIn("UNKNOWN", text)
        self.assertIn('logicalOperator="OR"', text)
        self.assertIn('relationalOperator="GreaterEqual"', text)
        self.assertIn('customMetricId="WeirdGauge"', text)
        self.assertIn('xsi:type="policies:ReactiveRuleProcedure"', text)
        self.assertNotIn("LearningProcedure", text)
        self.assertIn("#_pd_assemblyReplica", text)
        self.assertIn("#_rt_replica_lb", text)
        self.assertIn("shop.system#_asm_lb", text)
        self.assertIn("#_pd_infraPool", text)
        self.assertIn("#_rt_infra_environment", text)
        self.assertIn("#_rt_infra_linking", text)
        self.assertIn("shop.resourceenvironment#_link", text)
        self.assertIn("#_pd_competingConsumer", text)
        self.assertIn("#_rt_cc_broker", text)
        self.assertIn("shop.system#_asm_broker", text)
        self.assertIn("#_rt_cc_queue", text)
        self.assertIn("shop.repository#_queue", text)
        out = SHOP / "shop.elasticity"
        out.write_text(text, encoding="utf-8")
        try:
            errors = validate_instance(out, load_catalog(CATALOG))
            self.assertEqual(errors, [], errors)
        finally:
            out.unlink(missing_ok=True)

    def test_shipped_spd_instances_validate_without_placeholders(self):
        catalog = load_catalog(CATALOG)
        for src in sorted(INSTANCES.glob("*.xmi")):
            text = migrate_file(src)
            self.assertNotIn("migrationNote", text, src.name)
            if "ComposedTrigger" in src.read_text(encoding="utf-8"):
                self.assertIn('xsi:type="reactive:ComposedTrigger"', text, src.name)
            out = src.with_suffix(".elasticity")
            out.write_text(text, encoding="utf-8")
            errors = validate_instance(out, catalog)
            self.assertEqual(errors, [], (src.name, errors))
            out.unlink()


if __name__ == "__main__":
    unittest.main()
