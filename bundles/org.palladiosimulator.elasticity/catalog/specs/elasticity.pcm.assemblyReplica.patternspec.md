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

```text
scaleOut(Δ):
  for i in 1..Δ:
    u' := clone(unit)   # assembly + allocation as per handler
    if loadBalancer bound: rewire / register u' with loadBalancer

scaleIn(Δ):
  deregister from loadBalancer (if bound); remove Δ replicas
```

Handler id: `elasticity.pcm.assemblyReplica`.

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
