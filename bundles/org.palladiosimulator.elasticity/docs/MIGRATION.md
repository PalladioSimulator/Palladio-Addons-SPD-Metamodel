# Migrating SPD 1.0 → Elasticity 2.0

## Automated migrator

```bash
cd bundles/org.palladiosimulator.elasticity
python3 migration/migrate_spd_to_elasticity.py path/to/model.spd path/to/model.elasticity \
  --system path/to/system --resource-environment path/to/resourceenvironment --repository path/to/repository
python3 migration/validate_elasticity.py path/to/model.elasticity
```

Round-trip smoke test used in this branch:

```bash
python3 migration/migrate_spd_to_elasticity.py \
  examples/before-spd/InfrastructureSPD.xmi \
  /tmp/InfrastructureSPD.migrated.elasticity
python3 migration/validate_elasticity.py /tmp/InfrastructureSPD.migrated.elasticity
```

## Mapping table

| SPD 1.0 | Elasticity 2.0 |
|---------|----------------|
| `SPD` | `ElasticityViewpoint` |
| `SPD.targetGroups` | `scalableArchitecture.groups` |
| `SPD.scalingPolicies` | `policySet.policies` |
| `ElasticInfrastructure` | `ScalableGroup(INFRASTRUCTURE_POOL)` + `PatternApplication` → catalog `_pd_infraPool`, fill `_rt_infra_unit` |
| `ServiceGroup` | `ScalableGroup(HOMOGENEOUS_REPLICA)` + application → `_pd_assemblyReplica`, fill `_rt_replica_unit` |
| `CompetingConsumersGroup` | `ScalableGroup(CONSUMER_POOL)` + application → `_pd_competingConsumer`, fill `_rt_cc_unit` (+ queue/usage when present) |
| `unit` / `unitAssembly` | `RoleFilling` for the catalog `unit` RoleType |
| `ScalingPolicy` | `ElasticityPolicy` + `ReactiveRuleProcedure` |
| `scalingTrigger` + `adjustmentType` | `decision.trigger` + `decision.effect` |
| `SimpleFireOnValue` | `ComparisonTrigger` |
| `SimpleFireOnTrend` | `TrendTrigger` |
| `CPUUtilization` etc. | `ObservationSpec.metric` enum; an unknown stimulus becomes `MetricKind.CUSTOM` plus the SPD class name |
| `ComposedTrigger` | `ComposedTrigger` with `AND` / `OR` / `XOR`, recursively |
| `GreaterThanOrEqualTo` / `LessThanOrEqualTo` / `EqualTo` | `GreaterEqual` / `LessEqual` / `Equal` |
| PCM system, resource environment, repository (optional) | `loadBalancer` or `broker`, `environment`, `linkingResource`, `queue` |
| `StepAdjustment` | `StepAction` |
| `RelativeAdjustment` | `RelativeAction` |
| `AbsoluteAdjustment` | `AbsoluteAction` |
| `TargetGroupSizeConstraint` | same name under `groupConstraints` |
| `CooldownConstraint` / `IntervalConstraint` | same under `policyConstraints` |

## Not migrated automatically

| Artifact | Action |
|----------|--------|
| `semantic.ecore` configurations | Rebuild from groups + hints; keep live `elements` at runtime |
| Measuring points | Regenerate from `ObservationSpec` × `ScalableGroup` |
| Model-based / RL policies (Elasticity-Metamodel fork) | Hand-map to `LearningProcedure` (see FuzzyQLearning example). SPD policies become `ReactiveRuleProcedure` only. |
| GenModel / Java API clients | Use the Elasticity Java API. The SPD Ecore bundle remains the reader; its editors are not installed. |

## Where this branch is

1. The feature installs Elasticity model, edit, and editor. SPD editors, measuring points, and QVTO are not in the reactor.
2. The migrator reads SPD, including composed triggers, and fills optional PCM roles when those files are passed.
3. `enact.py` rewrites system, allocation, and resource environment for the three catalog patterns. `DefaultElasticityEnactment` is the call Slingshot should make.
4. Slingshot still has to switch its adjustment behavior over. Until then this repository proves the batch path.

## Compatibility with Palladio-Addons-Elasticity-Metamodel

That repo’s `TriggerBasedScalingPolicy` / `ModelBasedScalingPolicy` / `IScalable` are **conceptual predecessors**. Elasticity 2.0 in this repo should supersede them:

| Elasticity-Metamodel | This Elasticity 2.0 |
|----------------------|---------------------|
| `TriggerBasedScalingPolicy` | `ReactiveRuleProcedure` |
| `ModelBasedScalingPolicy` + `FuzzyQLearningModel` | `LearningProcedure` + `FuzzyQLearning` |
| `TargetGroup.scalableTarget → IScalable` | `ScalableGroup.patternApplication` (+ optional runtime `IScalable` projection) |

Well-known definitions live in [`catalog/pcm-well-known.elasticitycatalog`](../catalog/pcm-well-known.elasticitycatalog); the migrator emits hrefs into that catalog so SPD examples do not re-author role schemas. Enactment participants formerly only in semantic models (LB, linking, broker) become optional `RoleFilling`s when present; full semantics are in [`catalog/specs/`](../catalog/specs/).
