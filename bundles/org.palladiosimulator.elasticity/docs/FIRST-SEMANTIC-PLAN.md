# Plan: the first testable semantic

14 November 2026. Follows `SEMANTIC-DESIGN-PROPOSAL.md`. This slice stops at a Palladio model a later Slingshot run can load. The interpreter wiring itself is work in the Slingshot repository.

## What “done” means

Given a system, an allocation, a resource environment, an elasticity viewpoint, a policy id, and an integer delta, a tool in this repository writes a new system, allocation, and resource environment. The repository file is copied and not rewritten. A report says which rule fired and which element ids were created or removed. A refused step leaves the output identical to the input and says why.

The integer is the decision the interpreter has already taken. This slice does not evaluate triggers, rewards, or cooldowns.

## The one family in this slice

Homogeneous replica, wide variant, applied as a sequence of unit steps.

- The group’s unit role is an assembly context. The load-balancer role, when filled, is another assembly context. The container of the unit is the infrastructure pool the new replica may be placed on.
- `assembliesPerHost` is fixed by the caller from the initial allocation. When the caller omits it, it is the number of elastic unit assemblies on the unit container in the input, which is 1 for a single service.
- A scale-out step places the new assembly on a pool container that still has room. When none has room, the step clones the unit container, joins the clone to the linking resource that already connects the unit container, and places the assembly there. The load-balancer connector is copied with the new assembly as the provider.
- A scale-in step removes the newest clone, its connector, and its allocation. A container that no longer hosts an assembly is removed in that same step. The unit assembly and the unit container stay.
- A step that would leave the group outside its size constraint is not taken. Earlier steps in the same delta stand. A delta of which no step was taken is a refusal, and the models are unchanged.

No other pattern is enacted. An infrastructure policy or a consumer policy is a refusal with a reason, so the Slingshot side can tell a missing family from a crash.

## What this repository contains, so Slingshot can wire it

Slingshot keeps the call site it already has, the point after the filter where it invokes `MainTransformation`. For an elasticity model it should call the operation specified here instead of that transformation.

| Piece | Where | Role |
|---|---|---|
| Behaviour | `enactment/enact.py` | Reference. Reads XMI, writes XMI, prints a JSON report. Tested without Palladio on the classpath |
| Contract | `enactment/README.md` and `org.palladiosimulator.elasticity.enactment` | The request, the report, and the rule names Slingshot implements against |
| Fixture | `enactment/fixtures/payment/` | One service, one load balancer, one server. The input of the test |
| Test | `enactment/test_enact.py` | Scale-out adds a placed replica. Scale-in removes it. A full host adds a server. A size bound refuses |

The Java type uses EMF `Resource` and does not depend on the Palladio bundles, so this bundle still compiles in a plain EMF workspace. Slingshot supplies the method body by applying the same delta to the live resources, or, for a first integration, by exporting XMI, running the reference, and loading the result as the next model. The second option is enough to simulate the output. The first option is the later live wiring, and the report’s created and removed ids are the delta it applies. Objects the rule does not mention keep their ids.

## Out of this slice

The two-rule pending variant, queue workers, infrastructure-only policies, BigraphER text, boot delay, and the learning update. The QVTo path for SPD models stays as it is.
