# Enactment contract for Slingshot

The reference behaviour is `enact.py`. Slingshot does not embed this script in the event loop. It implements `org.palladiosimulator.elasticity.enactment.ElasticityEnactment` so that a live run and this tool produce the same Palladio views.

## Call

After the filter has accepted an integer for one policy, call:

```text
python3 enactment/enact.py \
  --system payment.system \
  --allocation payment.allocation \
  --resource-environment payment.resourceenvironment \
  --viewpoint payment.elasticity \
  --repository payment.repository \
  --policy _pol_pay \
  --delta 1 \
  --out out/
```

`--per-host` is the density taken from the allocation at the start of the run. Omit it and the tool counts elastic replica units on the unit container of this input. A running simulation must pass the value it stored at the start, because later steps change that container.

Exit `0` means at least one unit step was applied. Exit `2` means nothing changed. Exit `1` means the input could not be read. Stdout is a JSON report:

```json
{
  "applied": true,
  "rule": "replica-without-room",
  "steps": 1,
  "reason": "",
  "createdIds": ["_rc_app_r1", "_asm_pay_r1", "_conn_pay_r1", "_alloc__asm_pay_r1"],
  "removedIds": []
}
```

`rule` is `replica-with-room`, `replica-without-room`, `replica-scale-in`, `replica-mixed`, `infra-scale-out`, `infra-scale-in`, `infra-mixed`, `consumer-with-room`, `consumer-without-room`, `consumer-scale-in`, `consumer-mixed`, or `refused`.

## What the views must satisfy

For `HOMOGENEOUS_REPLICA` and a positive step that does not fit:

- a new resource container, copied from the unit container, including its processing specifications
- the linking resource that already connects the unit container also connects the new one
- a new assembly context of the unit’s component
- a new assembly connector from the load balancer to that assembly, when the load-balancer role is filled
- a new allocation context of that assembly on the new container
- the unit assembly, the load balancer, and the unit container keep their ids

A step that fits on a current container does not add a container. A scale-in removes the newest created replica, its connector, and its allocation, and removes a container only when that container would otherwise be empty. The size constraint stops further unit steps; earlier steps of the same delta remain.

Any other cardinality is `refused` with a reason. The output directory then holds the input views unchanged.

## Wiring in Slingshot

The call site is the one that today invokes `MainTransformation`. An SPD model keeps that call. An elasticity model calls `ElasticityEnactment.enact` with the live EMF resources and an `EnactmentRequest` carrying the policy id, the delta, and the initial assemblies-per-host.

The first integration may export the three views, run this tool, and load `out/` as the model to simulate. That is enough for a batch run. A live run applies `createdIds` and `removedIds` to the same resource instead of reloading, so elements the rule did not mention keep their identities. `DefaultElasticityEnactment` is that operation. It saves the three Palladio resources and the viewpoint, runs `enact.py`, and loads the result back into the same resources. Created and removed ids are the report from `enact.py`. A refusal does not reload, so the resources stay as they were. An applied step reloads the resource contents; EObject identity of untouched elements is not preserved across that reload.

Slingshot's `SpdAdjustmentBehavior` keeps the QVTO call for a legacy SPD model. When the policy model is an `ElasticityViewpoint`, it calls `DefaultElasticityEnactment.enact` instead of `MainTransformation`. Monitors for `MetricKind` stay in Slingshot.
