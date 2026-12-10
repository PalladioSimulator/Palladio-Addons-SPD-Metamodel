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

Normative behavior is `enactment/enact.py`, locked by `enactment/test_enact.py`. Dispatch key is `patternId`, and `cardinalitySemantics` must be `CONSUMER_POOL`. The queue is not cloned.

```text
scaleOut(Δ), one unit step at a time, while size max allows:
  same room rule as a replica, with the broker in the load-balancer role
  rule = consumer-with-room when a host still has room, otherwise consumer-without-room
  clone the worker assembly (_rN) and, when broker is filled, the connector from the broker to the worker
  do not clone the queue or the usage scenario

scaleIn(Δ):
  rule = consumer-scale-in
  remove the newest worker, its broker connector, and its allocation
  remove a container only when it would otherwise be empty, and it is not the unit container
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
