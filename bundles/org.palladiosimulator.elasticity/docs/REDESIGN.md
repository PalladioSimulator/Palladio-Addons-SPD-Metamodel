# Elasticity 2.0 — Metamodel redesign

Branch: `feature/elasticity-metamodel-v2`  
Bundle: `org.palladiosimulator.elasticity`  
NS URI: `http://palladiosimulator.org/Elasticity/2.0`

This is the **successor design** to SPD 1.0 (`org.palladiosimulator.spd`). SPD remains unchanged on this branch; Elasticity 2.0 is additive so tooling can migrate gradually.

## Motivation (short)

SPD encodes reactive threshold policies well, but:

1. `ScalingPolicy` always requires trigger + adjustment (blocks RL / model-based policies).
2. `TargetGroup` subclasses hardcode PCM pattern + type + enactment wiring.
3. Stimulus catalog is a closed inheritance tree.
4. The sibling `Palladio-Addons-Elasticity-Metamodel` already forked SPD for Fuzzy Q-Learning / SARSA — this metamodel **unifies** that direction.

## Conceptual model

```
PatternCatalog                          # shipped pcm-well-known.elasticitycatalog
  └── PatternDefinition*                # thin ontological types (SPMS-style)
        ├── patternId                   # → PatternHandler + sidecar spec
        ├── specRef                     # → catalog/specs/*.patternspec.md
        └── RoleType*                   # unit, loadBalancer, broker, …

Pattern spec sidecar (not Ecore)        # AT-style completions
  ├── Structure / Enactment
  ├── Analysis completion hooks
  └── Composition (provides/assumes/uses/conflicts)

ElasticityViewpoint
├── localCatalog?                       # research PatternDefinitions
├── ScalableArchitecture
│     └── ScalableGroup*
│           ├── cardinalitySemantics
│           ├── patternApplication      # ontological instance
│           │     ├── definition → PatternDefinition
│           │     └── RoleFilling* (all participants)
│           └── groupConstraints*
└── ElasticityPolicySet
      └── ElasticityPolicy*
            ├── target → ScalableGroup
            ├── decision → DecisionProcedure
            │     ├── ReactiveRuleProcedure (SPD-compatible)
            │     ├── LearningProcedure (RL)
            │     ├── ScheduledProcedure
            │     └── CompositeProcedure
            └── policyConstraints*
```

Shared control cycle: **observe → decide → filter(constraints) → enact(patternId) → (learn)**.

Architectural attachment = **definition vs application**. Full semantics = **sidecar specs** (see [PATTERN-CATALOG.md](PATTERN-CATALOG.md), [catalog/specs/](../catalog/specs/)).

## Package map

| Package | Role |
|---------|------|
| `core` | `NamedEntity` (PCM Entity–shaped id/name) |
| `scalable` | Groups, thin pattern catalog, applications |
| `policies` | Policy set, policies, decision procedures |
| `reactive` | Triggers / expectations (SPD SimpleFire*) |
| `observations` | MetricKind + ObservationSpec (replaces Stimulus hierarchy) |
| `actions` | ActionSpec + ActionSpace (replaces AdjustmentType) |
| `learning` | Reward, hyper-parameters, algorithms |
| `constraints` | Policy + group constraints |

## Before / after examples

| Concern | SPD 1.0 | Elasticity 2.0 |
|---------|---------|----------------|
| Reactive infra ASG | `examples/before-spd/InfrastructureSPD.xmi` | `examples/after-elasticity/InfrastructureReactive.elasticity` |
| Fuzzy Q-Learning | *(not expressible cleanly in SPD)* | `examples/after-elasticity/FuzzyQLearning.elasticity` |

See [COMPARISON.md](COMPARISON.md) for a side-by-side walkthrough.

## Migration

```bash
python3 migration/migrate_spd_to_elasticity.py \
  examples/before-spd/InfrastructureSPD.xmi \
  /tmp/migrated.elasticity

python3 migration/validate_elasticity.py /tmp/migrated.elasticity
```

Mapping rules are documented in [MIGRATION.md](MIGRATION.md).

## Validation

```bash
python3 migration/validate_elasticity.py
```

Checks Ecore structure + OCL-inspired instance rules without requiring Eclipse.

## Status / non-goals of this branch

**In scope:** abstract syntax, OCL sketch, examples, migrator, validation script, design docs.  
**Out of scope (follow-ups):** GenModel/Java codegen, QVTo semantics rewrite, Slingshot interpreter, measuring-point regen, web-editor palette.

How SimOxide/Slingshot SPD quirks (Q1–Q16) relate to this metamodel: [QUIRKS-ELASTICITY.md](QUIRKS-ELASTICITY.md).
