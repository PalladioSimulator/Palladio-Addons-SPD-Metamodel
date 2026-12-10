# Coupling the elasticity view type to Palladio

Working note, 13 November 2026. This note starts again from one question and stops before a new metamodel. It is the input to the next design decisions. It does not replace `REDESIGN.md`.

## The question

Palladio already has the views a performance analysis reads.

- The **repository** defines component types, interfaces, and service effect specifications.
- The **system** defines component instances (`AssemblyContext`) and the connectors that wire them.
- The **resource environment** defines the initial resources: resource containers and linking resources.
- The **allocation** defines the initial placement of assembly contexts onto resource containers.
- The **usage model** defines the workload.

An elasticity view type has to sit on these views and still let one architecture carry several decision procedures: a threshold rule, a schedule, a feedback law, a learned controller. The requirement that decides the design is this: when a policy fires on a target of a given type, the architectural performance consequences are unambiguous. After the enactment, it is determined what changed in the system, what changed in the allocation, what changed in the resource environment, and which of those views stayed as they were. A solver can be run on that result. An empty container, or a replica with no container, is not a result the view type may leave open.

The decision procedure answers only *how many*. The target type, read against the current allocation, answers *which elements of which views change*.

## What the existing views already fix

The five views are a division of responsibility, not five copies of the architecture. The Palladio book states them as structural views (repository, system), behavioural views (service effect specifications, usage), and deployment views (resource environment, allocation). A component instance exists in the system. It acquires processing resources only through an allocation context. A resource container contributes capacity only to the assemblies allocated on it. Connectors determine who calls whom, and therefore whose demand is scaled when a replica appears. The load balancer’s branching, where SPD rewrites it, is a service effect specification: the probabilities become \(1/N\) after a change in \(N\).

Hence an elasticity enactment is a coordinated edit of views that already exist. It is not a sixth architectural model. The elasticity view adds the groups an architect manages, the policies that decide a cardinality, and the correspondence from those groups into the Palladio elements. The initial system, allocation, and resource environment are the architecture before a decision. The same three views, after the reaction that belongs to the target type, are the architecture the analysis reads.

## How SPD does it

SPD splits the answer across a static invariant and two transformations. Both matter, and they do not say the same thing.

### The static language

`SPD.ocl` requires antinomical targets: a model contains infrastructure targets, or it contains service and competing-consumer targets. A single SPD file does not declare both. A policy points at exactly one target group and carries one trigger and one adjustment. The adjustment is a relative percentage, an absolute goal, or a step. That triple is enough for a threshold rule. It does not provide a place for a schedule or for a learned action space.

The target type selects the Palladio elements the group is anchored to.

| SPD target | Anchor in Palladio | What the architect named |
|---|---|---|
| `ServiceGroup` | `unitAssembly : AssemblyContext`, plus a load-balancing assembly assumed by the transformation | A replicated component instance and the connector structure around it |
| `CompetingConsumersGroup` | `unitAssembly : AssemblyContext` | A worker instance. The semantic configuration also holds the passive-resource queue and the consuming usage scenario |
| `ElasticInfrastructure` | `unit : ResourceContainer` | A container template. The documentation states that the containers are ones on which components are allocated |

### The semantic configuration

The QVTo entry point is `MainTransformation`. It receives the allocation, the system, the resource environment, the repository, the usage model, the SPD model, and a semantic `Configuration`. The configuration holds the enacted policy and one `TargetGroupCfg` per managed group, with the live elements: assembly contexts of a service, resource containers of an infrastructure, the linking resource, the load-balancing assembly, the broker, the queues.

The configuration is allowed to contain an `ElasticInfrastructureCfg` and service configurations together. The static XOR constrains the SPD file the architect writes. The transformation that produces a performance result already works with both configurations. That gap is the reason a redesign cannot copy the XOR and call the coupling solved.

### Top-down: the policy names a service or a consumer

`MainTransformation` takes this path when the enacted policy’s target is a service pattern. `TopDownTransformation` does four things, in order.

1. It rewrites the **system**. New assembly contexts are cloned from the unit, or existing ones are removed. For a service group the load balancer is rewired (`Wiring.qvto` assumes assembly connectors) and its branching is updated. For competing consumers the worker assemblies change; the queue and the usage scenario stay.
2. It reads the **allocation** to find the resource container of the unit assembly, and it looks up the `ElasticInfrastructureCfg` whose unit is that container. If none exists, the transformation stops: “No ElasticInfrastructureCfg exist which its unit hosts the unit of the service group.”
3. It derives how many containers the new assembly count needs. `max_assemblies_per_host` is the number of elastic unit assemblies already allocated on the unit container. The container count is \(\lceil \text{allocations} / \text{max per host} \rceil\). Containers are added only for the remainder that does not fit. On scale-in, containers that no longer host an allocation are removed.
4. It rewrites the **allocation** so every surviving assembly of the service sits on a container of that infrastructure, and it rewrites the **resource environment**, including the linking resource’s connected containers. Containers outside the infrastructure stay.

The performance consequences of a service policy are therefore fixed, and they are joint. The system gains or loses replicas and connector endpoints. The resource environment gains or loses containers only to restore the placement density that the initial allocation established. The repository types stay. The load balancer’s service effect specification is the behavioural view that changes. The usage scenario of a competing consumer stays; what changes is how many workers drain the same passive resource.

### Bottom-up: the policy names the infrastructure

`BottomUpTransformation` runs when the policy target is an `ElasticInfrastructure`. The infrastructure is adjusted by the policy’s adjustment: containers are cloned from the unit or removed, and the resource environment and linking resource follow. Then every service configuration and every competing-consumer configuration whose unit is allocated on that infrastructure unit is rewritten. For each container that does not yet host the unit’s component, the transformation creates the assembly context and the allocation context. The comment on the mapping states the invariant the result must satisfy: the number of service elements, the number of replicas of the unit, the number of resource containers, and the number of allocation contexts of the unit agree. The load balancer is updated to the new count. A homogeneous environment is assumed; the assertion is still a TODO.

The performance consequences of an infrastructure policy are also fixed. A new container brings a replica of each elastic assembly that lived on the template, wired as the unit was wired. The policy does not add a bare host. Scale-in drops the assemblies whose containers disappear, and drops the allocations with them.

### What SPD already decided

The target type selects the direction. The direction selects the views. The adjustment selects the integer. Spare capacity is visible in the top-down rule: a replica can be added without a new container when the current density allows it. Co-scaling is visible in the bottom-up rule: a container and the assemblies of its template move together. Both rules refuse to finish without a consistent triple of system, allocation, and resource environment.

What SPD does not decide is the multi-paradigm part. Both directions consume one `AdjustmentType`. A learned action \(\Delta \in \{-2,\ldots,+2\}\) or a scheduled goal has no interpretation in this semantic other than as that integer, and the static language cannot record the procedure that produced it. Mixed shops are excluded from the file the architect writes, while the semantic configuration needs the infrastructure configuration in order to enact a service policy.

## Where the elasticity viewpoint is ambiguous

Elasticity 2.0 keeps the useful separation: a `ScalableGroup` is an application of a pattern, and an `ElasticityPolicy` has a `DecisionProcedure` that may be reactive, scheduled, learned, or composite. A policy references one group. The pattern sidecars describe enactment per pattern: an infrastructure pool clones a resource container; an assembly replica clones an assembly context and may register it with a load balancer; a competing-consumer pool clones a worker and leaves the queue shared.

Each sidecar is locally coherent and globally unsigned. Nothing in the language says that a replica scale-out must allocate the new assembly, or that it must extend the resource environment when no container has room. Nothing says that an infrastructure scale-out must clone the assemblies allocated on the template. The composition sections mention a `uses` dependency from a replica application to an infrastructure capacity pool. That sentence is not a correspondence rule, and no reaction reads it. Questionnaire item E2 records the same hole: there is no inter-group constraint, and the decision is still open.

A policy on `PaymentService` can therefore mean any of the following, and the model does not say which: the system grows by one assembly and the allocation places it on an existing server; the system and the resource environment both grow; the system grows and the new assembly is unplaced. Only the first two have a Palladio performance reading. The view type, as it stands, accepts all three. The same ambiguity sits on `AppServerASG` in the other direction.

The procedures are not the source of this ambiguity. A threshold step of \(+1\), a schedule that sets the goal to 3, and a learner that emits \(+1\) are the same architectural edit once the target type and the current placement are known. The view type should keep that freedom and close the edit.

## How other semantics bind a decision to an architecture

The designs below are used here only for the binding between a control decision and an architectural change.

**Architectural templates** (Lehrig, 2018) treat a recurring structure as a completion of a Palladio model. Roles are filled by existing elements, and the completion produces a model the solvers can read. The elasticity catalog already follows this split for the static shape of a group: a pattern definition, role fillings, a sidecar. A scaling step is a completion parametrised by a cardinality. The template idea says what the sidecar must become: a function from the current Palladio views and an integer to a new triple of views, with the repository and the usage model either rewritten by that function or declared invariant. A sidecar that describes the clone and stays silent on the other views is an incomplete template.

**EUREMA** (Vogel and Giese, 2012) models the feedback loop itself and keeps it apart from the managed system. The execute step applies architectural operators to a runtime model. The separation of procedure and plant is the part worth keeping. EUREMA does not, by itself, say which Palladio view an operator edits. An operator whose effect is “scale the group” recreates the ambiguity. An operator whose effect is a concrete edit of assemblies, connectors, containers, and allocation contexts removes it. The elasticity view can use the first idea for the decision procedure and must use the second for enactment.

**Architecture-based adaptation in the Rainbow line** exposes a catalog of operators on an architectural model: add a component, add a connector, change a property. Precision comes from the operator, not from the strategy that chose it. The risk for this view type is to let the policy choose the operator. If one target admits several operators, the architect no longer knows the performance consequences from the target type alone. The operator has to be determined by the target type and the current allocation. The procedure chooses the parameter.

**Graph-rewriting accounts of reconfiguration** (architectural design rewriting, and bigraphical models of architectural reconfiguration such as ARCHERY) make the same requirement syntactic. A rule has a left-hand pattern and a right-hand pattern. Applying it replaces one architectural fragment by another. There is no residual “and then the runtime will decide whether a host appears.” That is the shape the elasticity reaction should have. Bigraphs are the candidate for writing those rules later; they are discussed on their own below.

## Alternative couplings

Each alternative is a way to answer the question. The procedure is free in all of them except the one that folds the architecture into the action. The comparison is on whether a firing has one performance reading.

### 1. Local enactment, one group, one pattern

This is the current viewpoint. The policy names a group. The pattern handler edits the elements of that group’s roles and nothing else.

A replica policy edits the system and, if the handler is careful, the allocation. An infrastructure policy edits the resource environment. Either edit can leave the triple inconsistent. The `uses` note in the sidecar records the architect’s intention and does not constrain the result. Mixed procedures are easy to express, because nothing about the procedure is tied to the edit. The performance reading is not unique. This alternative is how the ambiguity entered.

### 2. Restore the SPD XOR

An elasticity model contains only infrastructure groups, or only service and consumer groups. Enactment copies bottom-up or top-down.

Inside one family the consequences are as clear as SPD’s, including the spare-capacity behaviour of top-down and the co-scaling behaviour of bottom-up. A shop that has an application-server pool and a payment replica set cannot be one model, which is the case the viewpoint was opened to express. The semantic configuration of SPD already had to hold both families to enact a service policy. Putting the XOR back into the view type repeats a restriction the analysis step had already stepped around. Procedures can still vary. The architectural coverage cannot.

### 3. The policy names every view it edits

The action of a policy is a tuple: a system delta, an allocation delta, a resource-environment delta. The architect, or the learner, chooses the tuple.

The result can be made unambiguous by validating the tuple against Palladio well-formedness. The cost is that the decision procedure no longer decides a cardinality. A learner’s action space becomes the product of the view deltas. A schedule no longer has a single goal. The viewpoint starts to duplicate the system, the allocation, and the resource environment instead of corresponding to them. This is a precise language for a planner. It is a poor language for the policies the view type is meant to compare.

### 4. A joint target on every policy

Every policy names the service group and the infrastructure group, and it emits two integers.

Co-scaling can be written down. The real case in which the replica count changes and the container count stays, because the initial allocation still has room, has to be encoded as a second integer that happens to be zero. The procedure is asked to know about placement. Placement is a fact of the allocation view, and the top-down transformation already derives it from `max_assemblies_per_host`. Putting it into the action asks the threshold rule, the schedule, and the learner to each reimplement the placement.

### 5. Target type selects a reaction; the allocation selects the variant

The policy names one group and the procedure emits one integer, as today. The group’s pattern corresponds to fixed roles in the existing views. A reaction rule, owned by the pattern and not by the procedure, is the only legal edit. Where the current allocation admits more than one edit, the rule’s precondition selects exactly one.

For the three patterns SPD already enacted, the reactions are the following. They are the top-down and bottom-up transformations, stated as correspondence rules, with the XOR dropped so that one viewpoint may contain both groups.

**Assembly replica.** Roles: unit assembly context, optional load-balancing assembly context, and the infrastructure group on which the unit is allocated. The allocation view supplies that infrastructure; the architect does not choose it at firing time.

- If the decided count fits on the current containers at the density of the unit container, the reaction rewrites the system (assemblies and assembly connectors), the load balancer’s service effect specification, and the allocation. The resource environment is invariant. The repository types are invariant. The usage model is invariant.
- If the decided count does not fit, the same system and allocation edits apply, and the reaction also clones or removes containers and updates the linking resource, using the same ceiling that `transformElasticInfrastructure` uses. The new assemblies are allocated only onto containers of that infrastructure.

A replica reaction that cannot place every surviving assembly does not apply.

**Infrastructure pool.** Roles: unit resource container, optional environment, optional linking resource, and the set of replica or consumer groups whose unit assembly is allocated on that container.

- The reaction changes the container count by the decided integer, updates the linking resource, and for every such group clones or removes the unit assembly so that the homogeneous invariant holds: each container of the pool hosts the assemblies the template hosted, with connectors and load-balancer branching updated, and with allocation contexts for each of them.
- A reaction that adds a container and leaves it empty does not apply. A reaction that removes a container and leaves its assemblies unplaced does not apply.

**Competing consumers.** Roles: unit assembly, optional broker, optional passive-resource queue, optional usage scenario, and the infrastructure group given by the unit’s allocation.

- The worker assemblies, their wiring, and their allocation change with the decided count. The queue is not cloned. The usage scenario is not cloned. The resource environment follows the same spare-capacity test as the assembly replica.
- The performance consequence is more or fewer workers competing for the same passive resource, placed on containers that exist after the reaction.

Under this coupling, `PaymentFuzzyQLearning` emitting \(+1\) and `AppCpuScaleOut` emitting \(+1\) are different architectural events because their targets have different types, not because one is learned and the other is a threshold. If both target replica groups, the architectural event is the same family of reaction and only the integer differs. If payment’s servers still have room, the resource environment is untouched. If they do not, containers appear as part of the payment reaction, and the model records that they appeared because of placement, not because a second policy fired.

This is the coupling that meets the question. The alternatives above either leave the views unsigned, forbid the mixed architecture, or move placement into the decision procedure.

### What this asks of the view type

The metamodel change is small and should stay small.

- A scalable group keeps a pattern application whose roles are filled by elements of the existing views. String identifiers are a temporary form of those references. The correspondence itself is to `AssemblyContext`, `ResourceContainer`, `LinkingResource`, `PassiveResource`, and `UsageScenario`, which is what the SPD semantic configuration already stores as typed references.
- The allocation is the source of the placement edge. A replica group’s infrastructure is the group whose unit container is the container of the replica’s unit assembly. The viewpoint may display that edge. The architect does not maintain a second copy of it, except where an explicit override is one day required.
- The pattern catalog owns the reaction, including which views are rewritten and which are invariant. The sidecar text becomes that rule. The decision procedure stays free of it.
- The filter in observe–decide–filter–enact is the applicability check of the reaction. A decided integer that matches no rule is dropped. It is not enacted as a partial edit.
- `AllowMixedTargets` is then the normal case, because a service reaction refers to an infrastructure configuration. `SinglePatternOnly` remains a migration restriction, not the meaning of the view.

The open choices inside this coupling, to be made before the metamodel moves, are these.

1. Bottom-up homogeneity. SPD forces one replica of each template assembly per new container. A pool whose template hosts two assemblies per container, or hosts a fixed sidecar that must not scale, needs the density rule of the top-down path instead. The recommendation is to use the initial allocation as the template fragment in both directions: what is allocated on the unit container, and is a member of an elastic group, is what a new container receives. Assemblies allocated on the unit that belong to no elastic group stay put and do not multiply. SPD’s top-down code already ignores those assemblies when it counts `allServiceAssemblies`.
2. Whether a service reaction may add containers, or whether container changes are reserved for infrastructure policies and a service reaction is dropped when it does not fit. SPD’s top-down path adds containers. That keeps a service policy performance-relevant under saturation. Dropping it is simpler and leaves the architecture unchanged until an infrastructure policy fires, which is closer to a pod staying pending. The recommendation is the SPD top-down behaviour, because the view type is for analysis: the reaction should produce the architecture whose performance the policy is claiming to change, and it should record the container change as part of that reaction.
3. Load-balancer branching. It is a service-effect edit, not a system edit. The reaction has to name it, or analyses that read the old probabilities will not see the new cardinality.

## Bigraphs as the later semantic language

The reaction rules above can be written in QVTo, as SPD did, and still be the semantics. Bigraphs are the better language when we want the uniqueness of a consequence to be a property of the rule rather than a property of a transformation we have to read. They are proposed here as the semantic definition that follows the view-type decision, not as a replacement for the view type and not as something the architect draws.

Milner’s bigraph puts two structures on the same nodes. The **place graph** is a forest: nesting, locality, containment. The **link graph** is a hypergraph: connectivity, independent of nesting. A bigraphical reactive system adds reaction rules. A rule is a redex and a reactum, both bigraphs, so one rule may change placement, linkage, or both. Parametric rules take the integer the procedure decided. Sorting constraints restrict which nestings and links are well-formed, so a rule that would produce an illegal bigraph does not match.

The correspondence to Palladio is direct.

| Bigraph | Palladio view |
|---|---|
| Controls, the sorts of nodes | Repository types: component, resource container, load balancer, queue |
| Place graph: environment nests containers, a container nests the assemblies allocated on it | Resource environment together with allocation |
| Link graph: hyperedges between assemblies | System connectors, including the fan-out from a load balancer to its replicas |
| A parameter of a reaction | The integer produced by the decision procedure |
| An agent that does not match a rule | A decided adjustment that the filter drops |

A replica scale-out with spare capacity is a rule whose redex is a container that still has room, together with the unit assembly and the load-balancer link, and whose reactum adds an assembly node in that container and extends the link. A replica scale-out without room is a rule whose reactum also adds a container node under the environment and places the assembly there. An infrastructure scale-out is a rule whose redex is the template container and the elastic assemblies placed in it, and whose reactum is a second container with the same nested assemblies and the same links. The empty-container edit is not a rule. The unplaced-assembly edit is excluded by sorting: an assembly control is well-placed only inside a container control.

This is why the place graph and the link graph are the right split for the question. Palladio already separated placement from wiring, and then had to edit them together so that a performance result exists. A bigraph reaction is one edit of both. ARCHERY’s use of bigraphs for architectural reconfiguration shows that reaction rules can carry reconfiguration operations and that the resulting transitions can be checked against structural constraints. Archibald, Calder, and Sevegnani’s practical modelling work is the implementation route when the rules leave the page: a bigraphical programming library, with the Palladio views as a projection that a solver still reads. The projection is part of the semantics. Analysis stays on Palladio models. The bigraph is the definition of how those models are allowed to change.

What we would not ask of bigraphs: the choice among procedures, the reward, the cooldown, the business-hours window. Those remain in the view type. A reaction rule is identified by the pattern and by which precondition matched. The procedure is the source of the parameter.

## Decisions this note supports

1. The elasticity view type corresponds to the existing Palladio views. It does not contain a second system, a second allocation, or a second resource environment.
2. A decision procedure of any paradigm emits a cardinality decision for one group. It does not choose architectural operators.
3. Each pattern owns one reaction family. The current allocation selects the applicable variant. The family states, for every Palladio view, the edit or the invariant.
4. The SPD top-down and bottom-up transformations are the content of those families for the three existing patterns, with the static XOR removed so a service reaction may refer to the infrastructure that hosts it.
5. An adjustment that matches no reaction is not enacted.
6. Bigraphs are the candidate language for writing those reactions formally, after the families are accepted. The view type stays the architect’s model.

## Sources in this repository

- `bundles/org.palladiosimulator.spd/model/SPD.ocl` — `antinomicalTargets`
- `bundles/org.palladiosimulator.spd.semantic/model/semantic.ecore` — `Configuration` and the three `*Cfg` types
- `bundles/org.palladiosimulator.spd.semantic.transformations/transformations/spd/MainTransformation.qvto` — direction selected by the target type
- `.../topdown/TopDownTransformation.qvto` and `TopDownTransformationInfrastructure.qvto` — service policy, derived containers, \(\lceil n / \text{max per host}\rceil\)
- `.../bottomup/BottomUpTransformation.qvto` and `BottomUpTransformationServices.qvto` — infrastructure policy, homogeneous co-scaling
- `bundles/org.palladiosimulator.elasticity/catalog/specs/*.patternspec.md` — local enactments and the unsigned `uses` dependency
- `bundles/org.palladiosimulator.elasticity/docs/METAMODEL-DESIGN-QUESTIONNAIRE.md` — E2, coupling still undecided

## References

- S. Becker, H. Koziolek, R. Reussner. The Palladio component model for model-driven performance prediction. *Journal of Systems and Software*, 82(1), 2009.
- R. H. Reussner et al. *Modeling and Simulating Software Architectures — The Palladio Approach*. MIT Press, 2016. Structural, behavioural, and deployment view types.
- S. Lehrig. Architectural templates: engineering scalable software architectures. *Software: Practice and Experience*, 48(2):268–299, 2018.
- T. Vogel, H. Giese. A language for feedback loops in self-adaptive systems: executable runtime megamodels. *SEAMS*, 2012.
- R. Milner. *Bigraphical reactive systems: basic theory*. UCAM-CL-TR-523, University of Cambridge, 2001. Place graph and link graph.
- R. Milner. Bigraphs and their algebra. *Electronic Notes in Theoretical Computer Science*, 2008. DOI 10.1016/j.entcs.2008.04.002.
- A. Sánchez, L. S. Barbosa. Verifying bigraphical models of architectural reconfigurations. *TASE*, 2013. ARCHERY.
- B. Archibald, M. Calder, M. Sevegnani. Practical modelling with bigraphs. *Formal Aspects of Computing*, 2025. DOI 10.1145/3721142.
