# Palladio Addons — SPD & Elasticity metamodels

This repository hosts:

1. **Elasticity 2.0** — the language this branch ships and enacts  
2. **SPD 1.0 Ecore** — kept only so `migrate_spd_to_elasticity.py` can read old models. Editors, measuring points, the semantic model, and the QVTO transformations are not in the feature or the reactor.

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

SPD 1.0 is a migration input. Target kinds are subclasses (`ElasticInfrastructure`, `ServiceGroup`, `CompetingConsumersGroup`); every `ScalingPolicy` requires trigger + adjustment. Slingshot still calls the old QVTO until its adjustment behavior calls `DefaultElasticityEnactment` for an `ElasticityViewpoint`.

---

## Code generation status

| Artifact | SPD 1.0 | Elasticity 2.0 |
|----------|---------|----------------|
| `.ecore` | yes | yes (`model/Elasticity.ecore`) |
| GenModel / Java API | Ecore bundle only, kept as the migration reader | yes (`model` + `elasticity.edit` + `elasticity.editor`; plain EObject, no CDO) |
| Eclipse editors | not in the reactor or the feature | yes, installed by `org.palladiosimulator.spd.feature` (label: Elasticity Metamodel) |
| QVTo / semantic transformations | source remains on disk; not built or installed | `enactment/enact.py`, called from `DefaultElasticityEnactment` |
| Instance validation | EMF + tests, not in the reactor | Python `migration/validate_elasticity.py` |

The update site installs Elasticity 2.0. The feature id is unchanged so existing update-site coordinates keep resolving.

---

## What remains of SPD

The SPD Ecore bundle stays in the reactor so `migrate_spd_to_elasticity.py` can read old files. It is not installed. Editors, measuring points, the semantic model, and the QVTO transformations are out of `bundles/pom.xml` and out of the feature. Their source trees are still in the repository.

| Bundle family | Role |
|---------------|------|
| `org.palladiosimulator.spd` | Legacy reader for the forward transformation |
| `org.palladiosimulator.spd.edit`, `.editor`, `.semantic*`, `.measuringpoint*` | Not built, not installed |
| `org.palladiosimulator.elasticity` (+ edit/editor) | The language, the editors, and the enactment entry point |

Enactment in this repository is a batch proof: pass PCM views, an elasticity viewpoint, and an integer delta. Triggers, cooldowns, and learning stay in Slingshot. Slingshot's adjustment behavior still calls the old QVTO until it calls `DefaultElasticityEnactment` for an `ElasticityViewpoint`.

---

## Migrating instances (and keeping the codebase consistent)

### Instances (today)

```bash
cd bundles/org.palladiosimulator.elasticity
python3 migration/migrate_spd_to_elasticity.py path/to/model.spd path/to/model.elasticity \
  --system path/to/system --resource-environment path/to/resourceenvironment --repository path/to/repository
python3 migration/validate_elasticity.py path/to/model.elasticity
```

Mapping: [MIGRATION.md](bundles/org.palladiosimulator.elasticity/docs/MIGRATION.md).  
SPD target → catalog definition + `RoleFilling` for `unit` (and optional LB/queue/… when present).

### Codebase consistency (not done automatically)

| Layer | Action |
|-------|--------|
| **Metamodel clients** (Java `instanceof ElasticInfrastructure`, …) | Switch on `PatternDefinition.patternId` / roles via Elasticity Java API, or keep an SPD façade |
| **QVTo / SimOxide** | Replace per-EClass binding switches with `PatternHandler` + sidecar contracts |
| **Measuring points** | Regenerate from `ObservationSpec` × `ScalableGroup`. The SPD measuring-point bundles are not installed. |
| **Features / updatesite** | `org.palladiosimulator.spd.feature` installs the Elasticity plugins. The SPD Ecore stays out of the feature. |
| **Tests** | Port SPD instance tests through migrator; add Elasticity validator CI |

There is **no** bulk rewrite of `org.palladiosimulator.spd*` on this branch — by design.

---

## Compatibility with other tools

Other tools build on the SPD meta-model; it is evolving. Use tags to see which tool matches which SPD version (e.g. graphical syntax → [v0.1](https://git.rss.iste.uni-stuttgart.de/slingshot/spd-meta-model/-/commits/v0.1)).

Elasticity 2.0 is **not** yet a tagged runtime contract for Slingshot.

## License

This project is licensed under the [Eclipse Public License 2.0](LICENSE) (EPL-2.0), consistent with most PalladioSimulator projects.
