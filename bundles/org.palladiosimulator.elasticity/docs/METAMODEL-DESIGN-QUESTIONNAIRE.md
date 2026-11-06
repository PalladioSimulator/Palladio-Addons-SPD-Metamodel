# Elasticity 2.0 — Metamodel design review questionnaire

**Purpose:** Review each major design choice in the restructured metamodel, see **current design vs alternatives**, and record whether to **keep**, **change**, or **explore further**.

**How to answer:** For every item, tick one box and optionally write a short rationale.  
Symbols: `[ ] Keep` · `[ ] Change` · `[ ] Explore` · `[ ] Undecided`

**References:** `model/Elasticity.ecore`, `docs/REDESIGN.md`, `docs/COMPARISON.md`, `docs/QUIRKS-ELASTICITY.md`, `docs/FURTHER_CHANGES.md`

**Reviewer:** _________________ · **Date:** ________ · **Version reviewed:** Elasticity 2.0 (`feature/elasticity-metamodel-v2`)

---

## 0. Overall verdict (fill last)

| Question | Answer |
|----------|--------|
| Is Elasticity 2.0 the right successor direction vs keeping SPD 1.0 + bolt-ons? | `[ ] Yes` `[ ] No` `[ ] Hybrid / longer coexistence` |
| Priority for next iteration | `[ ] Stabilize AS + OCL` `[ ] Runtime/SimOxide` `[ ] Revisit structure` |
| Top 3 items marked **Change** or **Explore** | 1. ____  2. ____  3. ____ |
| Free-form overall comment | |

---

## Block A — Root architecture & separation of concerns

### A1. Viewpoint split: architecture vs policies

| | |
|--|--|
| **Current** | `ElasticityViewpoint` contains `ScalableArchitecture` (groups) **and** `ElasticityPolicySet` (controllers). Policies reference groups; they do not own PCM topology. |
| **Alt 1** | Single root like SPD (`SPD` owns both `targetGroups` and `scalingPolicies`) — flatter, closer to legacy. |
| **Alt 2** | Separate resources/files: architecture model vs policy model linked by URI (stronger separation, harder editing). |
| **Alt 3** | Policies nested *inside* each `ScalableGroup` (local control only; harder cross-group coordination). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### A2. Uniform `ScalableGroup` vs typed target subclasses

| | |
|--|--|
| **Current** | One `ScalableGroup` + `cardinalitySemantics` + `PatternApplication` → `PatternDefinition` + `RoleFilling`s (all participants). Sidecar specs hold enactment/analysis/composition. |
| **Alt 1** | Keep SPD-style subclasses (pattern baked into EClass). |
| **Alt 2** | Hybrid: abstract `ScalableGroup` with *optional* stereotype/profile facets for infra/service/consumer. |
| **Alt 3** | Separate packages per pattern with shared “elasticity aspect” (product-line style). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### A3. Mixed targets (`AllowMixedTargets` vs antinomical XOR)

| | |
|--|--|
| **Current** | No hard XOR between infra/service/consumer. Profiles suggested: `SinglePatternOnly` (safe default) vs `AllowMixedTargets`. |
| **Alt 1** | Restore hard OCL XOR like SPD (forbids mixed architectures). |
| **Alt 2** | Soft XOR: validator warning, not hard error. |
| **Alt 3** | Explicit **coupling** elements between groups (language-level interference/guards), not only profiles. |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

## Block B — Bindings, enactment, PCM integration

### B1. String refs vs typed PCM EReferences

| | |
|--|--|
| **Current** | `RoleFilling.elementRef` / observations use **string refs** (standalone-validatable; PCM optional). Overlay with typed refs proposed in `FURTHER_CHANGES.md`. |
| **Alt 1** | Always typed EReferences to PCM (SPD-like; needs PCM on classpath). |
| **Alt 2** | Dual: string *or* typed reference (union type / two features). |
| **Alt 3** | External mapping model (Elasticity IDs ↔ PCM IDs) — no refs inside `.elasticity`. |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### B2. Thin catalog + sidecar specs vs embedding full semantics in Ecore

| | |
|--|--|
| **Current** | Ecore: `PatternDefinition` + `RoleType`s only (LB/broker/linking as optional roles). Sidecar `*.patternspec.md` via `specRef`: enactment, analysis, composition. AT-style language vs completions. |
| **Alt 1** | Embed enactment/analysis/composition as first-class EClasses. |
| **Alt 2** | Free-form `patternId` + role strings in every model (no catalog). |
| **Alt 3** | Adopt full Palladio Architectural Templates (profiles + QVTo) instead of sidecars. |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### B3. Cardinality semantics enum

| | |
|--|--|
| **Current** | `INFRASTRUCTURE_POOL` / `HOMOGENEOUS_REPLICA` / `CONSUMER_POOL` / `CUSTOM` on the group; `PatternDefinition.defaultCardinalitySemantics` guides authors. Finer identity is `patternId` on the definition. |
| **Alt 1** | Derive cardinality only from `PatternDefinition` (drop enum on group). |
| **Alt 2** | Richer enum (e.g. VERTICAL, STATEFUL_REPLICA, GPU_POOL). |
| **Alt 3** | Free-form string kind only (no enum). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### B4. Where PatternHandler behaviour lives

| | |
|--|--|
| **Current** | Outside Ecore: SimOxide/QVTo/plugin registry keyed by `PatternDefinition.patternId`. Unknown id → fail closed. |
| **Alt 1** | Embed scripts inside the `PatternDefinition`. |
| **Alt 2** | Declarative enact primitives in the metamodel. |
| **Alt 3** | Hard-coded transformations only (no registry API). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

## Block C — Policies & decision procedures

### C1. Pluggable `DecisionProcedure` (vs monolithic ScalingPolicy)

| | |
|--|--|
| **Current** | `ElasticityPolicy` = target + `decision` + policyConstraints. Decision subtypes: Reactive / Scheduled / Learning / Composite. |
| **Alt 1** | Keep SPD: always trigger + adjustment on one class; learning as sibling metamodel only. |
| **Alt 2** | Strategy as external script/DSL string (maximum flexibility, weak typing). |
| **Alt 3** | MAPE elements as first-class (Monitor/Analyze/Plan/Execute packages). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### C2. One policy → one target

| | |
|--|--|
| **Current** | Each `ElasticityPolicy` references **exactly one** `ScalableGroup`. Multi-group control = multiple policies (or CompositeProcedure inside one policy). |
| **Alt 1** | One policy → many targets (broadcast / coordinated set). |
| **Alt 2** | Policy targets a *set expression* or architecture slice. |
| **Alt 3** | Hierarchical policies (parent policy constrains child groups). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### C3. `CompositeProcedure` (PRIORITY / AND / OR)

| | |
|--|--|
| **Current** | Nest decision procedures; `CompositionKind` = PRIORITY (default), AND, OR. Semantics of AND/OR on *actions* still thin. |
| **Alt 1** | Drop composite; only multiple top-level policies + priority attribute on policy. |
| **Alt 2** | Explicit arbitration object (conflict resolver) separate from procedures. |
| **Alt 3** | Only PRIORITY until AND/OR action semantics are specified; remove AND/OR literals. |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### C4. Learning as first-class `LearningProcedure`

| | |
|--|--|
| **Current** | observations + actionSpace + reward + hyperParameters + algorithm (Fuzzy Q / SARSA …). Shares pipeline with reactive. |
| **Alt 1** | Keep separate elasticity-addons metamodel for RL only. |
| **Alt 2** | Generic “opaque controller” with parameters map (no typed reward/algorithm). |
| **Alt 3** | Learning only via Composite wrapping reactive exploration (no dedicated class). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### C5. ScheduledProcedure vs IntervalConstraint-as-trigger

| | |
|--|--|
| **Current** | First-class `ScheduledProcedure` (interval/offset + effect). IntervalConstraint remains as policy constraint (blackout/active semantics still need clarity — quirks). |
| **Alt 1** | Only constraints (no ScheduledProcedure) — schedule = filter on reactive. |
| **Alt 2** | Only ScheduledProcedure; drop IntervalConstraint. |
| **Alt 3** | Unifyish IntervalConstraint into `BlackoutWindow` vs `ActiveWindow` vs `Schedule`. |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

## Block D — Triggers, observations, actions

### D1. `ObservationSpec` + `MetricKind` vs Stimulus EClass tree

| | |
|--|--|
| **Current** | Closed-ish enum `MetricKind` + `ObservationSpec` (scope, aggregation, optional pcmElementRef). Replaces `CPUUtilization` etc. subclasses. |
| **Alt 1** | Keep SPD stimulus inheritance tree. |
| **Alt 2** | Fully open metrics (string URI / registry), enum only as sugar. |
| **Alt 3** | Link to Palladio Metric Description / measuring-point models as the only metric source. |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### D2. `ComposedTrigger` (AND / OR / XOR)

| | |
|--|--|
| **Current** | Recursive `TriggerExpression` tree; LogicalOperator AND/OR/XOR. Runtime evaluation historically buggy (Q12). |
| **Alt 1** | Flat list of triggers with one operator (no nesting). |
| **Alt 2** | Drop XOR; only AND/OR. |
| **Alt 3** | Expression language string (e.g. OCL/boolean DSL) instead of object tree. |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### D3. Actions: `ActionSpec` / `ActionSpace` vs AdjustmentType

| | |
|--|--|
| **Current** | Reactive: `StepAction` / `RelativeAction` / `AbsoluteAction`. Learning: `ActionSpace` (e.g. discrete Δ range). |
| **Alt 1** | Keep SPD `AdjustmentType` naming and hierarchy. |
| **Alt 2** | Unify actions into “intent” (scale-out) + “magnitude” objects. |
| **Alt 3** | Unified action model for reactive and learning (always ActionSpace; reactive = singleton space). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

## Block E — Constraints

### E1. Split `GroupConstraint` vs `PolicyConstraint`

| | |
|--|--|
| **Current** | Group: size, thrashing (on `ScalableGroup`). Policy: cooldown, interval (on `ElasticityPolicy`). Clearer than SPD’s mixed bag. |
| **Alt 1** | All constraints on policy only. |
| **Alt 2** | All constraints on group only. |
| **Alt 3** | Constraint attachment points + reusable constraint library (many-to-many). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### E2. Coupling / interference constraints (missing today)

| | |
|--|--|
| **Current** | No first-class “group A may scale only if group B …” — left to multiple policies / runtime / thesis C1 hack. |
| **Alt 1** | Add `InterGroupConstraint` / `CouplingGuard` to metamodel. |
| **Alt 2** | Express only via CompositeProcedure / shared observations. |
| **Alt 3** | Keep out of language; document as profile + simulator feature. |

**Decision:** `[ ] Keep (no coupling element)` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

## Block F — Names, packaging, migration posture

### F1. Package / NS URI split (`scalable`, `policies`, `reactive`, …)

| | |
|--|--|
| **Current** | Several subpackages under Elasticity 2.0 NS family. |
| **Alt 1** | Single flat package (simpler tooling). |
| **Alt 2** | Align package names 1:1 with SPD (`targets`, `triggers`, …) for familiarity. |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### F2. Additive coexistence with SPD vs replace

| | |
|--|--|
| **Current** | Elasticity additive on branch; SPD unchanged; migrator provided. |
| **Alt 1** | In-place evolve SPD metamodel (breaking). |
| **Alt 2** | Long-term dual stack with no merge. |
| **Alt 3** | Elasticity as profile/aspect *on* SPD instances. |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### F3. Naming: “Elasticity” vs “SPD 2” vs other

| | |
|--|--|
| **Current** | `Elasticity` / `ElasticityViewpoint` / `ElasticityPolicy`. |
| **Alt 1** | `SPD2` / keep ScalingPolicy vocabulary for recognition. |
| **Alt 2** | `Autoscaling` / cloud-native naming (ASG, HPA metaphors). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

## Block G — Semantics & tooling boundaries

### G1. What belongs in metamodel vs runtime (SimOxide/Slingshot)

| | |
|--|--|
| **Current** | Abstract syntax + OCL sketch; aggregation windows, commit-on-success, composed-trigger eval largely **runtime** (quirks Q1–Q16). |
| **Alt 1** | Encode more semantics in metamodel (windows, EMA params, commit rules as first-class). |
| **Alt 2** | Even thinner AS; move reward/algorithm to external config. |
| **Alt 3** | Executable semantics package (e.g. normative “SS-EL-*” rules as model annotations). |

**Decision:** `[ ] Keep` `[ ] Change → Alt __` `[ ] Explore` `[ ] Undecided`  
**Why / notes:**

---

### G2. Priority for clarifying under-specified parts (rank 1–5)

Rank these (1 = do first):

| Topic | Rank | Comment |
|-------|------|---------|
| ComposedTrigger evaluation (Q12) | | |
| IntervalConstraint blackout vs active | | |
| CompositeProcedure AND/OR action merge | | |
| Aggregation windows / EMA (Q3) | | |
| Mixed-target enactment / QVTo | | |
| Inter-group coupling constraints | | |
| Typed PCM overlay | | |

---

## Quick scorecard (optional)

Rate **current design quality** 1–5 (5 = excellent):

| Dimension | Score | Note |
|-----------|-------|------|
| Expressiveness (reactive + learning + mixed groups) | /5 | |
| Simplicity / learnability | /5 | |
| SPD migration friendliness | /5 | |
| Tooling / validation readiness | /5 | |
| Fit for PersonaRAG / multi-target research | /5 | |
| Runtime realism (given quirks) | /5 | |

---

## Free-form: alternatives you want that are not listed

1.
2.
3.

---

## Summary table (for you to tick after the review)

| ID | Topic | Keep | Change | Explore | Undecided |
|----|-------|:----:|:------:|:-------:|:---------:|
| A1 | Viewpoint split | | | | |
| A2 | Uniform ScalableGroup | | | | |
| A3 | Mixed targets / XOR | | | | |
| B1 | String vs typed PCM refs | | | | |
| B2 | Binding vs hints | | | | |
| B3 | Cardinality enum | | | | |
| C1 | DecisionProcedure | | | | |
| C2 | One policy → one target | | | | |
| C3 | CompositeProcedure | | | | |
| C4 | LearningProcedure | | | | |
| C5 | Scheduled vs Interval | | | | |
| D1 | ObservationSpec | | | | |
| D2 | ComposedTrigger | | | | |
| D3 | ActionSpec / ActionSpace | | | | |
| E1 | Constraint split | | | | |
| E2 | Coupling constraints | | | | |
| F1 | Packages | | | | |
| F2 | Coexistence with SPD | | | | |
| F3 | Naming | | | | |
| G1 | AS vs runtime semantics | | | | |

---

*End of questionnaire. After filling, extract all **Change/Explore** items into a short redesign backlog ordered by Block G2 ranks.*
