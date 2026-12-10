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

Normative behavior is `enactment/enact.py`, locked by `enactment/test_enact.py`. Dispatch key is `patternId`, and `cardinalitySemantics` must be `INFRASTRUCTURE_POOL`. There is no second replica cardinality: each step clones the machine and the assemblies already allocated on it.

```text
scaleOut(Δ), one unit step at a time, while size max allows:
  rule = infra-scale-out
  clone the unit container as _iN (not _rN) and join it to the linking resource
  clone every assembly allocated on the unit container, the connectors that touch those assemblies,
  and an allocation of each clone onto the new container

scaleIn(Δ):
  rule = infra-scale-in
  remove the newest _iN container, the assemblies allocated only on it, their connectors, and their allocations
  the unit container is never removed
```

Image clones use the `_i` suffix so a later replica step does not treat them as replica members. Handler id: `elasticity.pcm.infraPool`.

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
