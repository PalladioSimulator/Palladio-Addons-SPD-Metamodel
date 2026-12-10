# Pattern spec: `elasticity.pcm.assemblyReplica`

Catalog definition: `_pd_assemblyReplica`  
Default cardinality: `HOMOGENEOUS_REPLICA`  
SPD ancestor: `ServiceGroup`

## Roles (catalog)

| Role | Kind | Required |
|------|------|----------|
| `unit` | `ASSEMBLY_CONTEXT` | yes |
| `loadBalancer` | `ASSEMBLY_CONTEXT` | no |

## Structure

- `unit` is the replicable assembly (homogeneous).
- `loadBalancer`, when filled, is an enactment participant (former “hint”): must differ from `unit`.
- Well-formedness: `loadBalancer <> unit`.

## Enactment

Normative behavior is `enactment/enact.py`, locked by `enactment/test_enact.py`. Dispatch key is `patternId`, and `cardinalitySemantics` must be `HOMOGENEOUS_REPLICA`.

```text
scaleOut(Δ), one unit step at a time, while size max allows:
  if a pool container still has room under assembliesPerHost:
    rule = replica-with-room
    place the new assembly on that container
  else:
    rule = replica-without-room
    clone the unit container (_rN), join it to the linking resource, place the assembly there
  clone the assembly (_rN) and, when loadBalancer is filled, the connector from the balancer to the unit
  allocate the new assembly

scaleIn(Δ):
  rule = replica-scale-in
  remove the newest _rN replica, its balancer connector, and its allocation
  remove the container only when that container would otherwise be empty, and it is not the unit container
```

A step that would cross the size bound is not taken. A delta of which no step was taken is a refusal and the views stay unchanged. Handler id: `elasticity.pcm.assemblyReplica`.

## Analysis

- Provides a **replica pool** of size N with shared provided interface.
- Completion: N× SEFF demand of `unit`; LB fan-out if `loadBalancer` bound.
- Dimension: N_replicas.

## Composition

```text
provides: CapacityPool(kind=homogeneousReplica, dimension=N)
assumes:  unit allocated on some ResourceContainer
uses:     infraPool.CapacityPool  when unit's hosts are members of an infraPool application
conflicts: two exclusive loadBalancer fillers on the same unit (application-time)
related:  competingConsumer may call into this pool via connectors
```
