# Semantics of the elasticity viewpoint

Detailed report, 14 November 2026. The viewpoint is the architect’s model. Its enactment semantics is a bigraphical reactive system whose projection is a Palladio model. Slingshot simulates that Palladio model. This report is the semantics. The design decisions it rests on are in `VIEWPOINT-PALLADIO-COUPLING.md`, `CLOUD-SCALING-SEMANTICS.md`, and `SEMANTIC-DESIGN-PROPOSAL.md`. The fragment that already runs is `enactment/enact.py`.

## 1. What a meaning has to fix

A policy fires on a group of a given kind and yields an integer. After that firing, a performance analysis has to know three things, and only these three, about the architecture.

- Which assembly contexts were added or removed, and which connectors were extended or cut. That is the system.
- Which resource containers were added or removed, and which linking resource connects them. That is the resource environment.
- Which of those assemblies sit on which of those containers. That is the allocation.

The repository types stay. The usage model stays. The load balancer’s branching probabilities are not a fourth architecture. They are \(1/N\), read off the number of replicas on the balancer’s link after the reaction. A solver that still has the old probabilities has not been given the result of the reaction.

An integer that does not correspond to any such edit is refused. The three views stay as they were. An empty container and an assembly with no container are not results the semantics can return, because neither is a Palladio model whose response time is determined.

The procedure that produced the integer is outside this meaning. A threshold step of \(+1\), a schedule that moves the goal by one, and a learner that emits \(+1\) are the same reaction when they name the same group. When several procedures are active on that group, the integer that enters the reaction is the maximum of their scale-out recommendations, inside the group bounds, and a scale-in enters only when every procedure allowed to scale in agrees. Cooldown, stabilization, and the time until a new container is in service decide whether the reaction is attempted and when its result becomes capacity. They do not decide which elements change.

## 2. Palladio, read as the two graphs of a bigraph

Milner’s bigraph puts two structures on one set of nodes. The place graph is a forest: nesting, locality. The link graph is a hypergraph: who is connected to whom, independent of nesting. A reaction rule replaces a redex by a reactum, and one rule may change places, links, or both. A site in the rule stands for the rest of the architecture and is copied through. A sorting discipline rejects nestings and links that are not well formed, so a rule that would build them does not match.

The correspondence used here is the one Palladio already drew, stated so that a reaction is one edit of both structures.

| Bigraph | Palladio |
|---|---|
| Control | A repository type: a component, a container kind, a queue, a load balancer |
| Node | An instance: an assembly context, a resource container, a linking resource, a passive resource |
| Place graph | The resource environment, together with the allocation. The environment node contains container nodes. A container node contains the assembly nodes allocated on it |
| Link graph | The system. An assembly connector is a hyperedge between a required port and a provided port. The fan-out from a load balancer is one hyperedge with one point per replica |
| Parameter of a rule | The integer of the policy |
| Node parameter | A processing rate on a container, copied from the unit container when a container is cloned |
| Site | Every Palladio element the redex does not mention. Its identity is kept |
| Failure to match | The enact step refuses. The views are unchanged |

A group is not a place and not a component. It is a link. Every node that belongs to a scalable group has one extra port joined to a group node. A rule matches that link, so a payment reaction does not rewrite the catalogue replicas that happen to sit in the same container. The group node is atomic. It does not appear in the resource environment or in the system. It is the viewpoint’s group, seen from the bigraph.

The controls of the first signature are these.

| Control | Where it sits | Ports |
|---|---|---|
| `Env` | A root | none |
| `Container` | Child of `Env` | one, joined to the pool’s linking resource |
| `Link` | Child of `Env`, atomic | one, the hyperedge the containers of one pool share |
| `Asm⟨C⟩` | Child of a `Container`, or of `Unplaced` in the two-rule variant | one per provided or required role that scaling rewires, plus the group port |
| `LB` | Child of a `Container` | one port for the fan-out, plus the group port when the balancer is itself elastic, which it is not in the shipped patterns |
| `Queue` | Atomic, child of `Env` | one, shared by the workers. The node is not cloned |
| `Unplaced` | Passive child of a root | none. Only the two-rule variant uses it |
| `Group` | Atomic | one port, the link that identifies the group |

Sorting \(\varphi\):

1. The parent of a serving `Asm⟨C⟩` or `LB` is a `Container`.
2. The parent of a `Container` is `Env`.
3. The parent of a `Link` or a `Queue` is `Env`.
4. The load balancer and the unit assembly are different nodes.
5. A `Queue` node in the reactum is the same node as in the redex.
6. An assembly may sit under `Unplaced` only when the group has selected the two-rule variant. The projection that builds the Palladio model drops every node under `Unplaced`. Those nodes are pending. They are not a demand on a processor.

A bigraph that breaks \(\varphi\) is not a state of this semantics.

## 3. Import and projection

Import builds the bigraph from a viewpoint and from the three Palladio views. Export builds the three views from the bigraph. Both are part of the semantics. A rule that cannot be imported from a concrete model, or whose reactum cannot be written back as those views, is not yet a rule of this language.

**Import.**

- Each resource container becomes a `Container` under `Env`. Its processing-rate specifications become parameters of that node.
- Each allocation context becomes parenthood: the assembly node is placed inside the container node it names.
- Each linking resource becomes a `Link` node. Every container in `connectedResourceContainers` joins that hyperedge with its single port.
- Each assembly context becomes an `Asm⟨C⟩` whose control \(C\) is the encapsulated component. Each assembly connector becomes a hyperedge between the ports named by its required and provided roles.
- Each role filling becomes a group link. The unit, and later its clones, link to the group node. The infrastructure group’s unit container is the container that owns the pool. Clones of that container join the same group link, so the pool is recoverable from the link rather than from a naming convention.
- The identity map records the Palladio object of every imported node. A site node keeps that object.

**Projection.**

- Parenthood of containers under `Env` is `resourceContainer_ResourceEnvironment`. Parameters of a container are its processing-resource specifications.
- Parenthood of an assembly under a container is an allocation context.
- Each hyperedge between assembly ports is an assembly connector. The load-balancer hyperedge of degree \(N\) is \(N-1\) connectors from the balancer to the replicas, or one connector plus the branching in the balancer’s service effect specification. The probabilities are \(1/N\). The first running fragment copies the connector and does not yet rewrite the service effect specification. The semantics requires that rewrite. A model whose balancer still branches uniformly over the old replica set has not been projected.
- The degree of the pool’s `Link`, restricted to containers of that group, is `connectedResourceContainers` of that linking resource. Containers of another pool stay on their own link. This is the clause that forbids the QVTo behaviour in which every linking resource is reconnected to every container.
- Fresh nodes receive new Palladio identities. The report of an enact step lists those identities as created, and lists deleted identities as removed. Anything in neither list is the same object as before the step.
- Cardinality of a group, the number a solver and a later policy both read, is the number of `Asm⟨C⟩` nodes of the unit’s component that are children of a container and linked to that group. Nodes under `Unplaced` do not count.

The repository file is not rewritten, apart from the derived balancer probabilities. The usage model is not rewritten. A competing-consumer reaction leaves the usage scenario and the queue node in place and changes how many workers drain that queue.

## 4. The reaction families

The integer \(\Delta\) is applied as \(|\Delta|\) unit reactions, in a fixed order of node identities, not by hash order. A unit reaction that would break a size bound or the sorting does not fire. Earlier unit reactions of the same integer stand. If none fired, the enact step is a refusal and the views are bit-for-bit the input. This is the wide variant, and it is the default: the model a solver reads is already placed.

The two-rule variant is the same families with the “no room” case split. At higher priority, an assembly under `Unplaced` is moved into a container of its pool that has room. At lower priority, and only when the first rule does not match, a container is cloned from the unit and the assembly is placed in it. A study that wants the pending interval selects this variant on the group. A study that wants the architecture after both the replica controller and the machine controller have finished selects the wide rule. The simulator does not choose.

Density \(m\), assemblies per host, is recorded from the allocation at the start of a run: the number of elastic unit assemblies placed on the unit container. For a single replica group that number is 1. It is not recomputed after a later step, because the unit container’s contents have then changed for reasons that are not the template.

### 4.1 Replica, room left

Redex. A `Container` linked to the replica’s group, holding fewer than \(m\) assemblies of that group, the unit assembly `Asm⟨Pay⟩` linked to the same group, and the load-balancer hyperedge \(x\) that already contains the unit. The rest of the architecture is a site.

Reactum. The same container, with one new `Asm⟨Pay⟩` inside it, linked to the group, and \(x\) extended by the new port. No new container. The resource environment is invariant. The system gains an assembly and a connector. The allocation gains one context on a container that already existed.

### 4.2 Replica, no room

Redex. Every container of the pool holds \(m\) assemblies of the group. The unit container is present with its parameters.

Reactum. A new `Container` under `Env`, with the unit container’s parameters, joined to the same `Link` and the same group. The new `Asm⟨Pay⟩` is inside that container, and \(x\) is extended. One reaction produces the system edit, the resource-environment edit, and the allocation edit together.

This is the reaction `enact.py` applies to the payment fixture, where \(m = 1\) and the single server is already full. The created identities are the new container, the new assembly, the new connector, and the new allocation context. The unit assembly, the load balancer, and the unit container keep their ids. The linking resource’s connected-container list gains the new container and keeps the old one.

### 4.3 Infrastructure

Redex. The unit `Container` and the elastic assemblies nested in it: those linked to a replica or consumer group, with their links to a load balancer or a queue. Assemblies allocated on the unit that belong to no elastic group are outside the redex.

Reactum. A sibling container with fresh nodes of those same controls, the same parameters, and the same links, joined to the pool’s `Link`.

A policy whose group is the infrastructure pool uses this family directly. Its integer is a number of containers. Each new container brings the elastic assemblies of the template, which is the baked image of an autoscaling group: one cardinality, the machine and the services in the image together. The current tool refuses this family. The refusal is deliberate. The rule is specified here and not yet executed.

### 4.4 Consumers

Redex. The `Queue` node, the broker link if the role is filled, and a container of the workers’ pool with room.

Reactum. New worker nodes inside that container, the queue hyperedge and the broker hyperedge extended, the queue node unchanged. If no container has room, the shape of §4.2 adds the container in the same wide reaction, or the two-rule variant leaves the worker under `Unplaced` until a container exists.

The passive resource and the usage scenario are invariant. The performance consequence is more or fewer workers contending for one queue, placed on containers that exist after the reaction.

### 4.5 Scale-in

Redex. An assembly of the group that is not the unit, linked to the group, and the container that parents it.

Reactum. That assembly and its ports are gone. If the container would have no assembly children and it is not the unit container, the container and its point on the `Link` go in the same reaction. The unit assembly and the unit container have no scale-in rule. A reaction that removed either of them does not exist, so it cannot match.

The payment tool does this. After a scale-out, a scale-in of one restores the original assemblies and the original single container.

## 5. The payment model, written out

The fixture `enactment/fixtures/payment/` is the smallest architecture in which the wide replica rule is visible. One load balancer and one payment assembly are allocated on `AppServer`. `AppServer` is connected to `LAN`. The payment group is a homogeneous replica with size at most 3. The application-server group is an infrastructure pool whose unit is `AppServer`. The enacted policy is the payment policy. The integer is \(+1\). Density is 1.

Place graph before the reaction, with the link graph named beside it:

```text
Env
  AppServer⟨cpu = 1⟩
    PaymentLB
    Payment
  LAN

links
  pay : PaymentLB.required — Payment.provided
  lan : LAN — AppServer
  gPay : Payment
  gApp : AppServer
```

`PaymentLB` is not on `gPay`. A rule that matched every assembly in `AppServer` would scale the balancer. The group link stops that.

The pool is full, so §4.2 matches. Place graph after the reaction:

```text
Env
  AppServer⟨cpu = 1⟩
    PaymentLB
    Payment
  AppServer_r1⟨cpu = 1⟩
    Payment_r1
  LAN

links
  pay : PaymentLB.required — Payment.provided — Payment_r1.provided
  lan : LAN — AppServer — AppServer_r1
  gPay : Payment — Payment_r1
  gApp : AppServer — AppServer_r1
```

The projection is a system with three assembly contexts and two assembly connectors, a resource environment with two containers on `LAN`, and an allocation that places `Payment_r1` on `AppServer_r1`. The balancer’s branching, once the projection writes it, is \(1/2\). A second \(+1\) produces `AppServer_r2` and `Payment_r2` the same way. A third \(+1\) does not fire: the group size is already 3, the bound is part of the filter, and the third unit reaction does not match. A following \(-1\) removes `Payment_r2` and `AppServer_r2` together, because that container would otherwise be empty.

Passed `--per-host 2`, the same \(+1\) matches §4.1 instead. `Payment_r1` is placed inside `AppServer`. `LAN` is unchanged. That is spare capacity: the replica reaction with the resource environment invariant. The fixture does not contain that density on its own, because a single unit on the template yields \(m = 1\). A run records \(m\) at the start and passes it in.

The infrastructure policy on `AppServer` is refused by the tool that runs today. Under §4.3 the same \(+1\) would clone `AppServer` together with `Payment`, and would not clone `PaymentLB`, because the balancer is not an elastic assembly of the template. The connector from the existing balancer would be extended, as in §4.2. The two policies differ in who is allowed to ask for the reaction. They do not differ in the shape of the placed result when \(m = 1\). They differ as soon as \(m > 1\): the replica policy then fills the existing server, and the infrastructure policy still adds a server and a payment assembly on it.

## 6. What each family does to each view

| Family | System | Allocation | Resource environment | Repository and usage |
|---|---|---|---|---|
| Replica, room left | New assembly, load-balancer link extended, branching \(1/N\) | New context on an existing container | Invariant | Invariant, apart from the derived branching |
| Replica, no room | The same system edit | New context on the new container | New container, parameters copied, joined to the pool’s linking resource | The same |
| Infrastructure | New assemblies for each elastic unit on the template, links extended | One new context per such assembly, on the new container | New container on the pool’s linking resource | The same |
| Consumers, room left | New worker, broker link extended, queue link extended | New context on an existing container | Invariant | Queue and usage scenario invariant |
| Consumers, no room | The same | New context on the new container | New container, as for a replica | Queue and usage scenario invariant |
| Scale-in | Assembly and its connector endpoints removed | Its allocation context removed | The container is removed only in the same reaction, and only when it would host nothing and it is not the unit | Invariant |

Pending, in the two-rule variant, is the absence of the new assembly from all three views. The bigraph holds it under `Unplaced`. The projection does not. A trace that logs the pending interval is logging a bigraph state that is not yet a Palladio model. The wide rule has no such state.

## 7. Cloud actions, as choices of family

The platforms in `CLOUD-SCALING-SEMANTICS.md` do not add families beyond this table. They choose a family, and they choose the wide rule or the two-rule variant.

- A scale set whose image contains the application is §4.3. One integer, one container, the services in the image.
- A horizontal pod autoscaler on a node pool with room is §4.1. The resource environment is invariant and the response time can still change.
- The same autoscaler when the pod does not fit, followed by a cluster autoscaler, is the two-rule variant. The wide rule is the state after the cluster autoscaler has placed the pod. GKE and AKS both forbid a second machine controller on that pool. The semantics has the same discipline: one family owns the container cardinality.
- Queue workers scaled on backlog per worker are §4.4. The target the cloud uses, acceptable latency divided by processing time, is how the procedure computes the integer. The reaction does not contain that formula.
- A vertical pod autoscaler changes a parameter of an existing node and does not match any family. It is refused by this semantics. If the larger request later makes the pod unschedulable, that is a separate machine reaction, not part of the vertical action.
- Mixed instance types would introduce a container control other than the unit’s. No rule in the signature does that. A pool of one template is the semantics that is defined.
- Forecast-only and an autoscaler that is off compute an integer and do not attempt a reaction. They are a filter result, identical in the views to a refusal.

## 8. SPD, as the subset this semantics generalises

SPD’s top-down transformation is §4.1 followed by §4.2, with \(m\) taken from the unit container, for a policy that names a service or a consumer. Its bottom-up transformation is §4.3, for a policy that names an infrastructure, with every elastic assembly on the template copied. The static language forbids one file from containing both target kinds. The semantic configuration the transformation actually reads already contains both. This semantics drops the exclusion, so a payment group and an application-server group coexist, and each policy still denotes one family.

The QVTo remains the enactment of SPD models and the correspondence oracle for the reactive homogeneous cases. Agreement is required on the number of assemblies, the number of containers, the placement of elastic assemblies, and the degree of the load-balancer link. Disagreement is required, and recorded as expected, where the QVTo is the known-wrong implementation: reconnecting every linking resource to every container, removing an empty container one enactment late, and choosing a container by hash order. Those three are not rules here. An elasticity model does not call `MainTransformation`.

## 9. What runs today, and what the report still specifies ahead of the tool

`enactment/enact.py` is the wide replica family, including scale-in, on XMI. It reads a system, an allocation, a resource environment, and a viewpoint, and it writes those views back. The payment tests check §4.1, §4.2, the size bound, and the refusal of an infrastructure policy. It does not yet:

- rewrite load-balancer probabilities,
- run §4.3 or §4.4,
- build an explicit bigraph or call a rewriter,
- keep the two-rule pending state,
- apply a delta to live EMF objects inside Slingshot.

The Java type `ElasticityEnactment` is the operation Slingshot implements at the old transformation call site. The Python tool is the behaviour that implementation is checked against. BigraphER, or another rewriter, is the definition the five families are still to be written in. Until those terms exist, this report is the definition, and the tool is the definition of the replica wide fragment only. A change to the replica behaviour is a failing test in `enactment/test_enact.py` before it is a change in a simulator.

## 10. The obligations of a later term language

Whoever writes the five families as bigraphical terms has to discharge the following, and nothing further.

1. One signature, the table in §2, with sorting \(\varphi\).
2. Import and projection as functions, identity-preserving on sites, with balancer degree \(N\) projected to probability \(1/N\).
3. Unit rules for §4.1–§4.5, wide variant, plus the prioritised pair for the pending interval.
4. A group link on every elastic node, so two replica groups in one container are two matches.
5. Linking-resource membership changed only for the pool’s own `Link`.
6. No rule whose reactum is an empty container or an unplaced serving assembly.
7. Correspondence with the SPD transformations on the reactive homogeneous cases, and recorded disagreement on the three known QVTo defects.

The procedures, the reward, the cooldown, and the boot delay stay in the viewpoint and in the interpreter. A reaction rule is identified by the pattern and by which redex matched. The procedure is only the source of \(\Delta\).

## References

- R. Milner. *Bigraphical reactive systems: basic theory*. UCAM-CL-TR-523, University of Cambridge, 2001.
- R. Milner. Bigraphs and their algebra. *Electronic Notes in Theoretical Computer Science*, 2008. DOI 10.1016/j.entcs.2008.04.002.
- A. Sánchez, L. S. Barbosa. Verifying bigraphical models of architectural reconfigurations. *TASE*, 2013.
- B. Archibald, M. Calder, M. Sevegnani. Practical modelling with bigraphs. *Formal Aspects of Computing*, 2025. DOI 10.1145/3721142.
- S. Becker, H. Koziolek, R. Reussner. The Palladio component model for model-driven performance prediction. *Journal of Systems and Software*, 82(1), 2009.
