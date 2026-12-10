# Elasticity 2.0 — Metamodel redesign

Branch: `feature/elasticity-metamodel-v2`  
Bundle: `org.palladiosimulator.elasticity`  
NS URI: `http://palladiosimulator.org/Elasticity/2.0`

This is the **successor design** to SPD 1.0 (`org.palladiosimulator.spd`). SPD remains unchanged on this branch; Elasticity 2.0 is additive so tooling can migrate gradually.

## Design history

`ElasticityViewpoint` is a late step in one design argument: keep the thing being controlled separate from the rule that controls it, and keep the kind of structure you scale as data you apply, not as a new type in the language. Each decade below is a design move. The viewpoint is where those moves meet cardinality control.

### 1960s — the policy sits inside the mechanism

Time-sharing (CTSS, then Multics) and the first virtual-machine monitors (CP-40/CP-67) made capacity a shared resource that had to be given out again as load changed. Allocation was a design problem. The rule that did the allocating was not a design object: scheduling, paging, and device assignment were mechanisms with a policy compiled into them. Two designs of 1968 point the other way. Dijkstra’s THE system is layered so that a decision at one level does not rewrite the levels under it. Denning’s working-set model separates the plant (the reference string) from the policy (which pages stay resident). The split is clear in the theory. In the running system it is still one program.

### 1970s — design the decision so it can be replaced

Parnas’s information hiding (1972) is the rule later elasticity languages keep rediscovering: put a decision behind an interface when that decision is the one likely to change. Hoare’s monitors separate the synchronization mechanism from the scheduling policy that chooses the next waiter. Policy can be swapped. What these designs still do not have is a model of the architecture being managed. The plant is the running machine, not an artifact you can analyse or rewrite on its own.

### 1980s–1990s — the architecture becomes the plant

Software architecture (Shaw and Garlan) makes structure a design object: components, connectors, and styles, studied apart from code. Reflection and metaobject protocols (Maes; Kiczales) add a second level, a base behaviour and a meta-level that observes it and changes it. Kramer and Magee’s configuration programming separates what a component does from the architectural configuration that wires components together, so a change of structure is an operation on that configuration. Architecture-based adaptation (Oreizy, Medvidovic, Taylor, late 1990s) then requires the adaptation manager to act on the architectural model, not on raw implementation objects. Design patterns (Gamma et al.) contribute a different cut that matters later: a recurring structure is a named pattern you apply, not a subclass you add to the language. Two decisions are now available that a scaling language can either keep apart or collapse: the managed system is a model, and a scalable structure is an application of a pattern.

### 2000s — the controller becomes an architectural element

Autonomic computing (IBM, 2001; Kephart and Chess, 2003) draws the split as a diagram. A managed element, and an autonomic manager that runs monitor–analyse–plan–execute over shared knowledge (MAPE-K). The manager is no longer an implicit loop inside the element. Feedback control of computing systems (Hellerstein, Diao, Parekh) makes the same cut in control terms: identify the plant, then design the controller. Architecture-based self-adaptation (Rainbow and the work after it) puts an architectural model in the knowledge slot, so the plan step reasons about components and properties. Palladio’s component model takes the plant side as far as prediction: the architecture is the model you analyse, and performance is derived from it before deployment. What these designs leave open is the shape of the control law. MAPE says there is a manager. It does not say whether that manager is a threshold, a schedule, or a learned policy, and it does not say whether the thing being scaled is a host pool, a replica set, or a worker pool.

### 2010s — elasticity glues three decisions back together

Cloud elasticity (Herbst, Kounev, and the autoscaling practice shipped with it) narrows the managed element to cardinality: how many instances of a unit exist. The design that became common puts three choices in one object. The kind of unit (a group of machines, a replica set, a pool of workers). The sensor (CPU, queue length, a custom metric). The law (a threshold and a step, sometimes a schedule). That object is easy to enact and closed to extension. A new metric is a new product feature. A learned controller does not fit a form that requires a threshold and a step. Two kinds of pool are either two unrelated objects or they are forbidden. Elasticity as speed and precision of scaling (Herbst’s definition) is a property of this loop, but the language of the loop has already fixed the loop’s shape.

### SPD — that coupled object, written as a metamodel

Palladio SPD records the 2010s object in Ecore.

- `TargetGroup` subclasses (`ElasticInfrastructure`, `ServiceGroup`, `CompetingConsumersGroup`) are the unit kind. Pattern, PCM type, and enactment wiring are the same EClass.
- `ScalingPolicy` requires a trigger and an adjustment, so the control law cannot be a schedule or a learned policy without breaking the type.
- Stimuli are a closed inheritance tree, so a new observation is a new EClass.
- One model is effectively one pattern family. Mixed pools are discouraged by construction.

The design is faithful to reactive threshold autoscaling. It gives back the separations the previous decades had already argued for: another policy, another pattern, another plant. A sibling metamodel (`Palladio-Addons-Elasticity-Metamodel`) then forks SPD to bolt on Fuzzy Q-Learning and SARSA, which is evidence that the control law needed a place of its own.

### The Elasticity viewpoint — separate them again

`ElasticityViewpoint` is the root that names the split MAPE drew and SPD left unnamed. It holds two branches and nothing else at the top.

- `ScalableArchitecture` is the plant. Groups change cardinality. The kind of group is not an EClass. It is a `PatternApplication` of a catalogued `PatternDefinition`: definition versus application, roles filled by PCM elements. That is the SPMS / architectural-template move, kept inside one linguistic Ecore level. Sidecar specs carry enactment and analysis completion, so the metamodel stays a language rather than a catalog of patterns.
- `ElasticityPolicySet` is the set of controllers. A policy targets a group and has a `DecisionProcedure`. The reactive rule is still there, and it is one procedure among others: schedule, learned law, composition. Observations and actions are catalogs (`MetricKind`, `ActionSpec`), not subclasses. Constraints filter the decision before it is enacted.

The cycle is MAPE with the plan step left open and the execute step keyed by `patternId`: observe, decide, filter, enact, and optionally learn. The viewpoint is the design decision that makes the cycle a model. The architecture being scaled and the policies that scale it are both explicit, and neither is baked into the other’s type.

## Conceptual model

```
PatternCatalog                          # shipped pcm-well-known.elasticitycatalog
  └── PatternDefinition*                # thin ontological types (SPMS-style)
        ├── patternId                   # → PatternHandler + sidecar spec
        ├── specRef                     # → catalog/specs/*.patternspec.md
        └── RoleType*                   # unit, loadBalancer, broker, …

Pattern spec sidecar (not Ecore)        # AT-style completions
  ├── Structure / Enactment
  ├── Analysis completion hooks
  └── Composition (provides/assumes/uses/conflicts)

ElasticityViewpoint
├── localCatalog?                       # research PatternDefinitions
├── ScalableArchitecture
│     └── ScalableGroup*
│           ├── cardinalitySemantics
│           ├── patternApplication      # ontological instance
│           │     ├── definition → PatternDefinition
│           │     └── RoleFilling* (all participants)
│           └── groupConstraints*
└── ElasticityPolicySet
      └── ElasticityPolicy*
            ├── target → ScalableGroup
            ├── decision → DecisionProcedure
            │     ├── ReactiveRuleProcedure (SPD-compatible)
            │     ├── LearningProcedure (RL)
            │     ├── ScheduledProcedure
            │     └── CompositeProcedure
            └── policyConstraints*
```

Shared control cycle: **observe → decide → filter(constraints) → enact(patternId) → (learn)**.

Architectural attachment = **definition vs application**. Full semantics = **sidecar specs** (see [PATTERN-CATALOG.md](PATTERN-CATALOG.md), [catalog/specs/](../catalog/specs/)).

## Package map

| Package | Role |
|---------|------|
| `core` | `NamedEntity` (PCM Entity–shaped id/name) |
| `scalable` | Groups, thin pattern catalog, applications |
| `policies` | Policy set, policies, decision procedures |
| `reactive` | Triggers / expectations (SPD SimpleFire*) |
| `observations` | MetricKind + ObservationSpec (replaces Stimulus hierarchy) |
| `actions` | ActionSpec + ActionSpace (replaces AdjustmentType) |
| `learning` | Reward, hyper-parameters, algorithms |
| `constraints` | Policy + group constraints |

## Before / after examples

| Concern | SPD 1.0 | Elasticity 2.0 |
|---------|---------|----------------|
| Reactive infra ASG | `examples/before-spd/InfrastructureSPD.xmi` | `examples/after-elasticity/InfrastructureReactive.elasticity` |
| Fuzzy Q-Learning | *(not expressible cleanly in SPD)* | `examples/after-elasticity/FuzzyQLearning.elasticity` |

See [COMPARISON.md](COMPARISON.md) for a side-by-side walkthrough.

## Migration

```bash
python3 migration/migrate_spd_to_elasticity.py \
  examples/before-spd/InfrastructureSPD.xmi \
  /tmp/migrated.elasticity

python3 migration/validate_elasticity.py /tmp/migrated.elasticity
```

Mapping rules are documented in [MIGRATION.md](MIGRATION.md).

## Validation

```bash
python3 migration/validate_elasticity.py
```

Checks Ecore structure + OCL-inspired instance rules without requiring Eclipse.

## Status / non-goals of this branch

**In scope:** abstract syntax, OCL sketch, examples, migrator, validation script, design docs.  
**Out of scope (follow-ups):** GenModel/Java codegen, QVTo semantics rewrite, Slingshot interpreter, measuring-point regen, web-editor palette.

How SimOxide/Slingshot SPD quirks (Q1–Q16) relate to this metamodel: [QUIRKS-ELASTICITY.md](QUIRKS-ELASTICITY.md).
