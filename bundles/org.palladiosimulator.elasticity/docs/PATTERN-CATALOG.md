# Architectural pattern catalog (thin MM + sidecar specs)

Elasticity 2.0 keeps the **metamodel thin** and puts full semantics in **sidecar pattern specs** (AT-style split: language vs completions).

```text
PatternCatalog                          # *.elasticitycatalog
  PatternDefinition
    patternId : String                  # → PatternHandler + sidecar
    defaultCardinalitySemantics
    specRef : String?                   # → specs/*.patternspec.md
    RoleType*                           # ALL participants (unit, LB, broker, …)

ScalableGroup
  PatternApplication
    definition → PatternDefinition
    RoleFilling*                        # role → RoleType, elementRef
```

There is **no** `HintApplication` / `HintKindDefinition`. Former enactment wiring (`loadBalancer`, `linkingResource`, `broker`) is optional `RoleType`s on the same definition.

**Shipped catalog:** [`catalog/pcm-well-known.elasticitycatalog`](../catalog/pcm-well-known.elasticitycatalog)  
**Sidecars:** [`catalog/specs/`](../catalog/specs/) — structure, enactment, analysis, composition (`provides` / `assumes` / `uses` / `conflicts`).

## Well-known PCM definitions

| `patternId` | Catalog id | Required roles | Optional roles |
|-------------|------------|----------------|----------------|
| `elasticity.pcm.infraPool` | `_pd_infraPool` | `unit` | `environment`, `linkingResource` |
| `elasticity.pcm.assemblyReplica` | `_pd_assemblyReplica` | `unit` | `loadBalancer` |
| `elasticity.pcm.competingConsumer` | `_pd_competingConsumer` | `unit` | `queue`, `usageScenario`, `broker` |

## Example application

```xml
<groups ... cardinalitySemantics="HOMOGENEOUS_REPLICA">
  <patternApplication definition="../../catalog/pcm-well-known.elasticitycatalog#_pd_assemblyReplica">
    <roleFillings role="../../catalog/pcm-well-known.elasticitycatalog#_rt_replica_unit"
        elementRef="…#_assembly" elementKind="ASSEMBLY_CONTEXT"/>
    <roleFillings role="../../catalog/pcm-well-known.elasticitycatalog#_rt_replica_lb"
        elementRef="…#_assembly_lb" elementKind="ASSEMBLY_CONTEXT"/>
  </patternApplication>
</groups>
```

## Custom / research patterns

1. Add a `PatternDefinition` + roles (catalog or `viewpoint.localCatalog`).
2. Write a `.patternspec.md` (enactment + analysis + composition) and set `specRef`.
3. Register a `PatternHandler` for `patternId`.
4. Unknown ids → fail closed at setup.
