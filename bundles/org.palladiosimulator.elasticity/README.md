# org.palladiosimulator.elasticity (Elasticity 2.0)

Successor design to SPD 1.0 (`org.palladiosimulator.spd`): a **generic elasticity-policy metamodel** that separates scalable architecture (plant) from decision procedures (controllers), and attaches groups to PCM via a **thin pattern catalog** plus **sidecar semantics**.

Branch: `feature/elasticity-metamodel-v2`  
NS URI: `http://palladiosimulator.org/Elasticity/2.0`

---

## Current design (what we keep)

### Conceptual split

```text
ElasticityViewpoint
├── localCatalog?                    # research PatternDefinitions (optional)
├── ScalableArchitecture
│     └── ScalableGroup*
│           ├── cardinalitySemantics   # what N means (hosts / replicas / workers / custom)
│           ├── patternApplication     # ontological instance of a catalog definition
│           │     ├── definition → PatternDefinition
│           │     └── RoleFilling*     # all participants (unit, LB, broker, …)
│           └── groupConstraints*
└── ElasticityPolicySet
      └── ElasticityPolicy*            # target + DecisionProcedure + constraints
```

Shared control cycle: **observe → decide → filter(constraints) → enact(patternId) → (learn)**.

### Thin catalog + sidecar specs (AT-style practical split)

| Layer | Where | Contents |
|-------|--------|----------|
| **Language (Ecore)** | `model/Elasticity.ecore` | `PatternCatalog` → `PatternDefinition` (`patternId`, `RoleType*`, `specRef`) → `PatternApplication` / `RoleFilling` |
| **Shipped types** | `catalog/pcm-well-known.elasticitycatalog` | `infraPool`, `assemblyReplica`, `competingConsumer` |
| **Full semantics** | `catalog/specs/*.patternspec.md` | Structure, enactment rewrite, analysis completion, composition (`provides` / `assumes` / `uses` / `conflicts`) |

Motivation for definition vs application: OMG **SPMS** (roles + bindings) and Atkinson/Kühne ontological instantiation within one linguistic Ecore level — **without** multilevel/clabject tooling. Sidecars mirror Architectural Templates’ “language vs completions” split without EMF profiles.

**Cardinality** = pool size *N* (how many live units), not “CPUs on one host”.  
`INFRASTRUCTURE_POOL` → # hosts; `HOMOGENEOUS_REPLICA` → # assemblies; `CONSUMER_POOL` → # workers.

### Policies

- `ReactiveRuleProcedure` — SPD-compatible triggers + effects  
- `LearningProcedure` — first-class RL (Fuzzy Q-Learning / SARSA, …)  
- `ScheduledProcedure` / `CompositeProcedure`  
- Observations / actions as open catalogs (`MetricKind` + `CUSTOM`), not a closed stimulus EClass tree  

### Layout

| Path | Contents |
|------|----------|
| `model/` | `Elasticity.ecore` + `Elasticity.ocl` + `Elasticity.genmodel` |
| `src/` | EMF-generated Java model (interfaces, `impl`, `util`) |
| `catalog/` | Well-known pattern catalog + `specs/` sidecars |
| `examples/before-spd/` | SPD 1.0 reference |
| `examples/after-elasticity/` | Migrated / synthetic Elasticity instances |
| `migration/` | `migrate_spd_to_elasticity.py`, `validate_elasticity.py` |
| `docs/` | Redesign, comparison, explorers, questionnaire, thesis notes |

```bash
python3 migration/validate_elasticity.py
python3 migration/migrate_spd_to_elasticity.py \
  examples/before-spd/InfrastructureSPD.xmi /tmp/out.elasticity
```

### Docs entry points

| Doc | Purpose |
|-----|---------|
| [docs/REDESIGN.md](docs/REDESIGN.md) | Design history (1960s → viewpoint) and overview |
| [docs/PATTERN-CATALOG.md](docs/PATTERN-CATALOG.md) | Catalog + sidecar contract |
| [docs/METAMODEL-EXPLORER.html](docs/METAMODEL-EXPLORER.html) | Full-screen metamodel + before/after callouts |
| [docs/METAMODEL-CHANGES-SLIDES.html](docs/METAMODEL-CHANGES-SLIDES.html) | Intro slides |
| [docs/SPD-TO-ELASTICITY.html](docs/SPD-TO-ELASTICITY.html) | Side-by-side example migration |
| [docs/METAMODEL-DESIGN-QUESTIONNAIRE.html](docs/METAMODEL-DESIGN-QUESTIONNAIRE.html) | Design questionnaire |
| [docs/COMPARISON.md](docs/COMPARISON.md) / [MIGRATION.md](docs/MIGRATION.md) | SPD mapping |
| [docs/QUIRKS-ELASTICITY.md](docs/QUIRKS-ELASTICITY.md) | SimOxide/SPD quirks vs MM |

---

## What was discarded (and why)

| Discarded | Why |
|-----------|-----|
| **SPD target subclasses** (`ElasticInfrastructure`, `ServiceGroup`, `CompetingConsumersGroup`) | Pattern baked into EClass; blocks research patterns without metamodel regen |
| **Closed binding subclasses** (`ResourceContainerTemplateBinding`, `AssemblyReplicaBinding`, `CompetingConsumerBinding`) | Same problem; replaced by catalog `patternId` + roles |
| **Free-form `ArchitecturalBinding { patternId, BindingRole* }` without a catalog** | Every model re-authored role schemas; weak migration / no shared contracts |
| **`EnactmentHint` / `HintKindDefinition` / `HintApplication`** | Redundant with optional roles (`loadBalancer`, `linkingResource`, `broker`). Hints folded into `RoleType`s |
| **Full multilevel EMF** (clabjects, potency, MetaDepth) | Correct theory for ontological levels; too heavy for Palladio/EMF tooling — explicit `definition` reference is enough |
| **Embedding full AT in Ecore** (profiles, QVTo completions as metamodel) | Wrong layer: Elasticity steers cardinality; AT completes architecture. We keep a thin MM + sidecar specs instead of adopting AT wholesale |
| **Monolithic `ScalingPolicy` (mandatory trigger + adjustment)** | Blocks learning / scheduled / composite control laws |
| **Closed Stimulus EClass tree** | Replaced by `ObservationSpec` + `MetricKind` / `CUSTOM` |
| **Hard antinomical XOR** (infra vs service vs consumer in one SPD) | Softened: uniform groups; mixed targets via profiles (`AllowMixedTargets`) |

SPD 1.0 plugins in this repo are **unchanged**; Elasticity 2.0 is additive so tooling can migrate gradually.

---

## Shipped catalog pathmap (like `PCM_MODELS`)

Same mechanism as `org.palladiosimulator.pcm.resources` (`pathmap://PCM_MODELS/`):

| Logical URI | Resolves to |
|-------------|-------------|
| `pathmap://ELASTICITY_CATALOG/` | `platform:/plugin/org.palladiosimulator.elasticity/catalog/` |

In a child Eclipse that includes this plug-in, **Load Resource…** can use:

```text
pathmap://ELASTICITY_CATALOG/pcm-well-known.elasticitycatalog
```

The **Elasticity tree editor** loads that catalog automatically when you open a `.elasticity` file (read-only in the resource set), so `PatternApplication.definition` / `RoleFilling.role` can resolve without a manual Load Resource.

Instance hrefs should prefer the pathmap form (examples already do). Relative `../../catalog/...` paths are obsolete for runtime use.

## Codegen

`model/Elasticity.genmodel` drives standard EMF code (plain `EObject`, not CDO — unlike SPD):

| Bundle | Role |
|--------|------|
| `org.palladiosimulator.elasticity` | Model API (`src/`) |
| `org.palladiosimulator.elasticity.edit` | Item providers |
| `org.palladiosimulator.elasticity.editor` | Tree editors + wizards |

Regenerate from Eclipse (Generate Model / Edit / Editor Code) or headless:

```bash
eclipse -nosplash -data /tmp/ws \
  -application org.eclipse.emf.codegen.ecore.Generator \
  -model -edit -editor -forceOverwrite \
  path/to/org.palladiosimulator.elasticity/model/Elasticity.genmodel
```

## Explicitly out of scope (this branch)

- Tests plugins / Elasticity feature on the updatesite  
- QVTo / SimOxide `PatternHandler` registry implementation  
- Slingshot interpreter for all `DecisionProcedure` subtypes  
- Measuring-point regeneration  
- Typed PCM EReference overlay (string `elementRef` kept for standalone validation)

See [docs/FURTHER_CHANGES.md](docs/FURTHER_CHANGES.md).
