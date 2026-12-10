# Initial proposal: a bigraph semantics for the elasticity viewpoint, and its place in Slingshot

Working proposal, 14 November 2026. It follows `VIEWPOINT-PALLADIO-COUPLING.md` and `CLOUD-SCALING-SEMANTICS.md`. It is a design to decide, not a specification and not a simulator change.

## Decisions this proposal asks for

1. The viewpoint stays the architect’s model. The semantics of an enactment is a bigraphical reactive system. Slingshot never simulates a bigraph. It simulates the Palladio models that a projection reads off the bigraph after a rule has fired.
2. The SPD semantic bundles stay. They remain the enactment of SPD models. They are a correspondence oracle for the reactive cases they already implement. They are not the definition of the viewpoint, and the viewpoint’s enact path does not call them.
3. The Slingshot hook does not move. The interpreter still observes, decides, and filters. Where it today calls `MainTransformation`, an Elasticity run calls the reaction applicator instead. Palladio elements that the rule does not touch keep their identities, so monitors and the discrete-event state survive the step.

## How the semantic is divided

Three layers, and each layer owns one question.

| Layer | Owns | Does not own |
|---|---|---|
| Viewpoint | Groups, role fillings, procedures, constraints, and which reaction variant an analysis uses | How a system, an allocation, and a resource environment are edited |
| Bigraphical reactive system | Which edits are legal for a pattern and an integer, and what the result looks like | Which procedure produced the integer, cooldowns, learning updates |
| Slingshot interpreter | Time, measurements, the decision, the filter, when the result becomes capacity, the learning update after a successful enact | A second copy of the reaction rules |

The cycle is the one already stated for the viewpoint. Observe, decide, filter, enact, and then learn. Enact is the only step whose meaning is a reaction. Decide produces one integer for one group. When several procedures are active on that group, the integer is the maximum of the scale-out recommendations, clamped to the group bounds, and a scale-in is passed on only when every procedure that is allowed to scale in agrees. That composition happens before enact. A cooldown, a stabilization window, and a disruption budget are filters on whether enact is attempted. A vertical change of a resource request is not a rule of this system.

The variant is part of the viewpoint because RQ5 distinguishes an exact two-step reading from a declared collapse. A group may use the wide rule, in which a replica that does not fit and the machine that receives it appear in one reaction. Or it may use the two-rule form: an unplaced assembly is placed into a container with room at higher priority, and a container is added only when that rule does not match. The simulator reads the choice. It does not invent it. The wide rule is the default, because the result the solver sees is then the placed architecture. The two-rule form is how a study keeps the pending interval.

## The bigraph specification

One signature. The controls are the Palladio types the patterns already name: environment, container, linking resource, assembly of a component type, load balancer, queue, worker, broker, and a passive control `unplaced`. An assembly control has one port for each provided and required role that scaling rewires. A container has one port, joined to the linking resource of its pool. A group is not a place. Each elastic node carries a link to a group node, and a rule matches on that link, so two replica groups on one architecture do not scale each other.

Sorting is the performance condition. A serving assembly is a child of a container. An assembly may be a child of `unplaced` only in the two-rule variant, and the projection omits those nodes. A container is a child of the environment. The load balancer and the unit are different nodes. A queue node is not duplicated by a worker rule. A result that breaks the sorting is not a match.

Five families. The integer is the parameter. The current place graph selects the rule inside the family.

| Family | Redex, in words | Reactum |
|---|---|---|
| Replica, room left | A container of the group below the unit’s density, the load-balancer link, the group link | One more assembly in that container, the load-balancer link extended. No new container |
| Replica, no room | Every container of the pool full, the unit container as the template | A new container of the unit’s control and parameters, the new assembly inside it, the new container on the pool’s linking edge, the load-balancer link extended |
| Infrastructure | The unit container and the elastic assemblies nested in it, with their links | A sibling container with fresh nodes of those controls and the same links. Assemblies on the unit that belong to no elastic group are outside the redex |
| Consumers | The queue node, the broker link, a container with room | New worker nodes, the queue link and the broker link extended, the queue node unchanged. Without room, the replica-without-room shape adds the container |
| Scale-in | A non-unit assembly of the group, and a container that would be left empty | The assembly and its ports leave. A container is removed only in the same rule that removes or moves its last assembly |

The context of the architecture is a site in every rule, so everything the redex does not mention is copied through. The load-balancer probabilities are not a separate edit. The projection sets each branch to \(1/N\) from the degree of that hyperedge. The cardinality of a group is the number of its unit-control nodes that are children of a container.

The projection is part of the specification, not an implementation detail. Parenthood is the allocation. Containers under the environment are the resource environment. The link graph is the system connectors. Parameters on a container, such as processing rate, are copied from the unit. Fresh nodes receive new Palladio identities. Nodes in the site keep the identities they were imported with.

Two cloud behaviours are deliberately absent, and the rules must not grow them back. A new container joins the linking edge of its own pool, which is the opposite of the current transformation that reconnects every link to every container. A container is not removed one enactment after it became empty. Both of those are recorded simulator quirks of the QVTo, Q6 and Q7, and a correspondence test should fail if the bigraph reproduces them.

## Whether the old semantic is still needed

Yes, for two jobs, and no, for a third.

SPD models that Slingshot already runs are enacted by `MainTransformation`, which branches into the top-down and bottom-up QVTo. That path is the meaning of those models today. Removing it strands every SPD experiment. The bundles `org.palladiosimulator.spd.semantic` and `org.palladiosimulator.spd.semantic.transformations` stay, and an SPD file continues to call them.

The same transformations are the oracle for the subset the new rules must cover. A reactive policy on a homogeneous infrastructure, and a reactive policy on a service whose unit sits on that infrastructure, have an expected Palladio result in the top-down and bottom-up scripts. The correspondence suite runs the QVTo and the bigraph on those inputs. They must agree on the number of assemblies, the number of containers, the allocation of elastic assemblies, and the load-balancer degree. They are expected to disagree where the QVTo is the known-wrong implementation: the linking-resource rewrite, the one-step-late removal of an empty container, and the choice of container by hash order. Those disagreements are written down as expected. They are not defects in the bigraph.

The old semantic is not the definition of the viewpoint. It accepts only a trigger and an adjustment, the static language forbids a file that contains both an infrastructure target and a service target, and the configuration object that the transformation actually needs already contains both. Extending that QVTo with learning, schedules, and mixed groups would make the ambiguous sidecar the runtime. The viewpoint’s enact path therefore does not call `MainTransformation`. A migrated model runs on the reaction applicator. The `Configuration` types in `semantic.ecore` are not reused. What the import needs from them is the idea of a live index, node identity to Palladio object, and that index belongs to the applicator.

`ReactiveOnly` together with `SinglePatternOnly` is the profile under which a migrated model may still be compared with the QVTo. `AllowMixedTargets` is the profile under which only the bigraph path is meaningful, because that is the case the QVTo does not define.

## How the bigraph is coupled to Slingshot

Slingshot’s discrete-event engine stays on Palladio models. The bigraph is built at the enact step and discarded after the projection. Measurements, resource demands, and the event queue never move into the reactive system.

The call site is the one the quirk list already names. After the filter accepts an integer, the SPD interpreter invokes the QVTo. An Elasticity interpreter invokes the applicator with the current allocation, system, resource environment, the viewpoint, the group, the integer, and the chosen variant. The repository and the usage model are read and not rewritten, except for the load-balancer probabilities the projection derives.

The applicator does four things.

1. **Import.** Walk the three Palladio views and the role fillings. Build the place graph from the allocation and the resource environment, and the link graph from the assembly connectors. Record a map from bigraph node to the existing EObject. Group links come from the role fillings, not from a fresh structural search.
2. **Match.** Select the family from the pattern. Try the room rule or the template rule according to the variant and the place graph. Apply it `|\Delta|` times, or once with the integer as a parameter, in a fixed node order. No match means the enact failed.
3. **Project.** Compute the delta: objects to add, objects to remove, connectors to rewire, allocation contexts to add or drop, linking-resource membership of the pool, load-balancer probabilities. Apply that delta to the same EMF resource the simulator is running. Do not rebuild the resource from scratch.
4. **Return.** Success, or failure. On failure the Palladio models are unchanged.

The interpreter commits constraint and learning state only after success. That is the repair already proposed for the quirk in which state is committed even when the transformation fails. On success it applies the delta, drops monitors for deleted elements, and only then runs the learning update. The time at which the new capacity serves is a separate interpreter delay, the boot and registration delay. The reaction itself is instantaneous in the bigraph. Collapsing the two would make every policy faster than the platform it stands for.

The definition of the rules and the code in the hot path are not the same artifact. The rules are written in a bigraphical rewriter, BigraphER being the practical candidate, and the correspondence suite executes them there. The simulator calls a Java applicator that implements the same five families and is tested against the rewriter on the correspondence inputs. Putting the rewriter in the event loop would make every scaling step a process boundary. Keeping the rules only as comments above a Java edit would repeat the sidecar problem: the text and the enact drift. The rewriter is the definition. The applicator is the runtime. A failing correspondence test blocks the applicator, not the other way round.

Identity is the constraint that makes this usable in a running simulation. A site node’s Palladio object is the same object after the step, with the same id, so open service calls and resource demands that refer to it remain valid. A fresh node is a new object. A removed node is a deleted object, and the interpreter reports the deletion. The order of new containers and new assemblies is the order of the match, which is specified, so two runs of the same trace allocate the same way.

SPD runs are untouched. The interpreter dispatches on the model it was given. An SPD model calls `MainTransformation`. An Elasticity model calls the applicator. There is no adapter that lowers an Elasticity policy to an `AdjustmentType` in order to reuse the QVTo, because that lowering cannot represent a schedule, a learner, or a mixed shop, and it would hide the cases where the QVTo is the wrong result.

## What is left open

The proposal is initial on four points.

- The concrete signature of ports per component, and the BigraphER text of the five families. The families above are the design. The terms are the next document.
- Whether `|\Delta|` is a parameter of one rule or a sequence of unit rules. A sequence is easier to compare with the QVTo loops and easier to interrupt with a size constraint. One parametric rule is closer to a desired-capacity write. The recommendation is the sequence of unit rules, because the filter can refuse the next unit when the bound is reached, and each unit has a determined Palladio delta.
- How large a boot delay is, and whether it is a property of the container control or of the policy. The reaction does not include it. The interpreter must be given a number before traces are compared with a cloud run.
- The Java home of the applicator. It belongs with the Slingshot interpreter, behind the enact call, and the rule texts belong with this metamodel, next to the pattern catalog, so the definition ships with the viewpoint.

## What this replaces in the earlier plans

`MIGRATION.md` and the repository README describe step 3 as a retarget of the QVTo onto pattern identifiers. This proposal replaces that step. The QVTo stays the SPD enactment and the correspondence oracle. The Elasticity enactment is the applicator behind the same interpreter call. `FURTHER_CHANGES.md` item 1 under semantics, a handler registry keyed by pattern, remains right as the way the applicator selects a family. The handler is the family, and the body of the handler is the reaction, not a new QVTo mapping.
