# Palladio Addons — SPD & Elasticity metamodels

This repository hosts:

1. **SPD 1.0** — Scaling Policy Definition (stable / legacy simulation path)  
2. **Elasticity 2.0** — successor design (additive on branch `feature/elasticity-metamodel-v2`)

---

## Schematic overview — Elasticity 2.0 (current design)

```mermaid
flowchart TB
  subgraph viewpoint [ElasticityViewpoint]
    SA[ScalableArchitecture]
    PS[ElasticityPolicySet]
    LC[localCatalog optional]
  end

  subgraph plant [Plant]
    SG[ScalableGroup]
    PA[PatternApplication]
    RF[RoleFilling]
    GC[GroupConstraints]
  end

  subgraph catalog [Thin pattern catalog]
    PC[PatternCatalog]
    PD[PatternDefinition]
    RT[RoleType]
    SPEC["sidecar *.patternspec.md"]
  end

  subgraph control [Controllers]
    EP[ElasticityPolicy]
    DP[DecisionProcedure]
    RR[Reactive]
    LP[Learning]
    SP[Scheduled / Composite]
  end

  viewpoint --> SA --> SG
  viewpoint --> PS --> EP
  viewpoint --> LC
  SG --> PA --> RF
  SG --> GC
  PA -->|definition| PD
  RF -->|role| RT
  PC --> PD --> RT
  PD -.->|specRef| SPEC
  LC -.-> PD
  EP -->|target| SG
  EP --> DP
  DP --> RR
  DP --> LP
  DP --> SP
```

**Control cycle:** observe → decide → filter(constraints) → enact(`patternId`) → (learn).

| Idea | Meaning |
|------|---------|
| **Cardinality** | Pool size *N* (hosts / replicas / workers), not CPUs on one machine |
| **Catalog** | Shared `PatternDefinition` + `RoleType`s (unit, loadBalancer, …) |
| **Application** | Per-group `RoleFilling`s with PCM `elementRef`s |
| **Sidecar** | Enactment / analysis / composition — not in Ecore |

Details: [`bundles/org.palladiosimulator.elasticity/README.md`](bundles/org.palladiosimulator.elasticity/README.md) · [REDESIGN](bundles/org.palladiosimulator.elasticity/docs/REDESIGN.md) · [explorer](bundles/org.palladiosimulator.elasticity/docs/METAMODEL-EXPLORER.html)

---

## Schematic overview — SPD 1.0 (legacy)

```mermaid
graph
    A[Scaling Policy]
    B>Adjustment Type]
    C[Scaling Trigger]
    D((Target Group))
    PCon{Policy Constraints}
    TCon{Target Group Constraints}
    PCon -- constraints on the policy --> A
    TCon -- constraints on the group --> D
    C -- trigger firing --> A
    A --> B
    B -- adjusts the target --> D
    D --> C
```

SPD remains the metamodel used by existing Slingshot / SimOxide paths. Target kinds are subclasses (`ElasticInfrastructure`, `ServiceGroup`, `CompetingConsumersGroup`); every `ScalingPolicy` requires trigger + adjustment.

---

## Code generation status

| Artifact | SPD 1.0 | Elasticity 2.0 |
|----------|---------|----------------|
| `.ecore` | yes | yes (`model/Elasticity.ecore`) |
| GenModel / Java API | yes (edit/editor/tests bundles) | yes (`model` + `elasticity.edit` + `elasticity.editor`; plain EObject, no CDO; no tests yet) |
| Eclipse editors | yes | yes (generated tree editors; no feature/updatesite entry yet) |
| QVTo / semantic transformations | `spd.semantic*` | not retargeted |
| Instance validation | EMF + tests | Python `migration/validate_elasticity.py` |

Elasticity on this branch is **abstract syntax + EMF model/edit/editor + examples + docs + migrator**. No Elasticity feature on the updatesite yet, no SimOxide handler registry.

---

## What to do with the SPD bundles

**Keep them.** Elasticity is additive; do not delete or rename SPD plugins until a cutover is agreed.

| Bundle family | Role during coexistence |
|---------------|-------------------------|
| `org.palladiosimulator.spd` (+ edit/editor/tests) | Production SPD API & editors |
| `org.palladiosimulator.spd.semantic*` | Runtime / QVTo enactment for SPD |
| `org.palladiosimulator.spd.measuringpoint*` | Measuring points for SPD stimuli |
| `org.palladiosimulator.elasticity` (+ edit/editor) | Elasticity 2.0 Ecore + generated model/edit/editor (this branch) |

Suggested phases:

1. **Coexistence** — ship Elasticity beside SPD; migrate examples with the Python migrator; review via docs explorers.  
2. **Feature/updatesite** — add Elasticity feature including model/edit/editor.  
3. **Semantics** — `PatternHandler` registry keyed by `patternId`; retarget QVTo/SimOxide off SPD EClasses onto catalog roles + sidecars.  
4. **Tooling** — measuring points from `ObservationSpec`; richer editors / web palette.  
5. **Deprecate SPD** — read-only import via migrator; then freeze or archive SPD plugins.

Until step 3, **simulation still runs on SPD**. Elasticity models are design/validation artifacts.

---

## Migrating instances (and keeping the codebase consistent)

### Instances (today)

```bash
cd bundles/org.palladiosimulator.elasticity
python3 migration/migrate_spd_to_elasticity.py path/to/model.spd path/to/model.elasticity
python3 migration/validate_elasticity.py path/to/model.elasticity
```

Mapping: [MIGRATION.md](bundles/org.palladiosimulator.elasticity/docs/MIGRATION.md).  
SPD target → catalog definition + `RoleFilling` for `unit` (and optional LB/queue/… when present).

### Codebase consistency (not done automatically)

| Layer | Action |
|-------|--------|
| **Metamodel clients** (Java `instanceof ElasticInfrastructure`, …) | Switch on `PatternDefinition.patternId` / roles via Elasticity Java API, or keep an SPD façade |
| **QVTo / SimOxide** | Replace per-EClass binding switches with `PatternHandler` + sidecar contracts |
| **Measuring points** | Regenerate from `ObservationSpec` × `ScalableGroup` (SPD measuringpoint bundles stay until then) |
| **Features / updatesite** | Add Elasticity feature (model/edit/editor exist); keep SPD feature for compatibility tags |
| **Tests** | Port SPD instance tests through migrator; add Elasticity validator CI |

There is **no** bulk rewrite of `org.palladiosimulator.spd*` on this branch — by design.

---

## Compatibility with other tools

Other tools build on the SPD meta-model; it is evolving. Use tags to see which tool matches which SPD version (e.g. graphical syntax → [v0.1](https://git.rss.iste.uni-stuttgart.de/slingshot/spd-meta-model/-/commits/v0.1)).

Elasticity 2.0 is **not** yet a tagged runtime contract for Slingshot.

## License

This project is licensed under the [Eclipse Public License 2.0](LICENSE) (EPL-2.0), consistent with most PalladioSimulator projects.
