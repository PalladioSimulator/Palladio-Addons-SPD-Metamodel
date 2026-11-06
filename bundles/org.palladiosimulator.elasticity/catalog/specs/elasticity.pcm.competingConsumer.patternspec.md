# Pattern spec: `elasticity.pcm.competingConsumer`

Catalog definition: `_pd_competingConsumer`  
Default cardinality: `CONSUMER_POOL`  
SPD ancestor: `CompetingConsumersGroup`

## Roles (catalog)

| Role | Kind | Required |
|------|------|----------|
| `unit` | `ASSEMBLY_CONTEXT` | yes |
| `queue` | `PASSIVE_RESOURCE` | no |
| `usageScenario` | `USAGE_SCENARIO` | no |
| `broker` | `ASSEMBLY_CONTEXT` | no |

## Structure

- `unit` = consumer / worker assembly.
- `queue` = shared passive resource drained by workers.
- `usageScenario` = closed workload that drives drain (optional).
- `broker` = enactment participant that fans work to workers (former “hint”).

## Enactment

```text
scaleOut(Δ):
  for i in 1..Δ:
    w' := clone(unit)
    if broker bound: register w' with broker
    // queue / usageScenario typically shared — not cloned

scaleIn(Δ):
  deregister from broker; remove Δ workers
```

Handler id: `elasticity.pcm.competingConsumer`.

## Analysis

- Provides a **consumer pool** of size N competing on `queue` (if bound).
- Completion: N× worker SEFF; queueing network / passive resource contention; optional usageScenario open/closed load.
- Dimension: N_workers.

## Composition

```text
provides: CapacityPool(kind=consumerPool, dimension=N)
assumes:  if queue bound, workers access that PassiveResource
uses:     infraPool / assemblyReplica capacity when workers or broker are hosted there
conflicts: —
related:  often paired with assemblyReplica (API) producing into queue
```
