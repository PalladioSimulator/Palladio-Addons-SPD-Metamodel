# Pattern spec: `elasticity.pcm.infraPool`

Catalog definition: `_pd_infraPool`  
Default cardinality: `INFRASTRUCTURE_POOL`  
SPD ancestor: `ElasticInfrastructure`

## Roles (catalog)

| Role | Kind | Required |
|------|------|----------|
| `unit` | `RESOURCE_CONTAINER` | yes |
| `environment` | `RESOURCE_ENVIRONMENT` | no |
| `linkingResource` | `LINKING_RESOURCE` | no |

## Structure

- `unit` is a template container cloned on scale-out.
- If `linkingResource` is filled, new containers attach to that LAN/fabric.
- `environment` (when filled) is the resource environment owning new containers.

## Enactment

```text
scaleOut(Δ):
  for i in 1..Δ:
    c' := clone(unit)
    if environment bound: add c' to environment
    if linkingResource bound: connect c' to linkingResource

scaleIn(Δ):
  remove Δ live clones of unit (LIFO or policy); detach linking edges
```

Handler id: `elasticity.pcm.infraPool`.

## Analysis

- Provides a **host capacity pool** of size N (live containers).
- Completion: each live unit contributes processing resources / linking delay to the PCM blackboard.
- Dimension for elasticity curves: N_hosts.

## Composition

```text
provides: CapacityPool(kind=infrastructure, dimension=N)
assumes:  unit is a valid ResourceContainer template
uses:     —
conflicts: —
related:  assemblyReplica.uses → this CapacityPool when replicas allocate onto these hosts
```
