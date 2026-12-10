# Cloud scaling semantics that a performance model can take

Working note, 13 November 2026. Companion to `VIEWPOINT-PALLADIO-COUPLING.md`. That note asks which Palladio views a policy may change. This note asks the same question from the systems that already run the policies: Amazon Web Services, Microsoft Azure, Google Cloud, and Kubernetes. The aim is the semantic a model can adopt, not a catalog of products.

## The question

A cloud scaling action is meaningful for a Palladio analysis when the action has a determined effect on the system, the allocation, and the resource environment. The clouds do not leave that effect to the controller that chose the integer. They fix it by the kind of object the policy is attached to.

Two objects recur.

- A **replica** is a copy of a service that can take work: an EC2 instance whose image already contains the application, an ECS task, a Kubernetes Pod, an Azure scale-set instance, a Compute Engine VM created from an instance template. Adding one changes how demand is divided, once the copy is placed and registered with the load balancer or the queue.
- A **machine** is a resource container: an EC2 instance as capacity, a Kubernetes node, a VMSS instance used as a node, a MIG VM used as a node. Adding one changes the pool of processing resources. It changes a service’s performance only when some replica is placed on it, or when replicas that were contending are spread onto it.

The procedures that choose the integer also recur, and they are independent of which object they are attached to: a step when a threshold holds, a target-tracking law, a schedule, a forecast, a queue-backlog law. Kubernetes, ECS, and the three hyperscalers all offer more than one of these on the same kind of object. That is the multi-paradigm fact the view type has to express. The architectural consequence stays with the object.

## One unit, the application baked into the machine

EC2 Auto Scaling, Azure Virtual Machine Scale Sets, and Compute Engine managed instance groups are the same construction when the launch template or instance template contains the application.

The group has a minimum, a maximum, and a desired capacity. A scaling policy changes the desired capacity. The platform then launches or terminates instances from that one template, and a load balancer distributes traffic to the instances that are in service. A new instance is at once a new resource container and a new replica of whatever the image contained. There is no second cardinality for the service. This is the infrastructure policy SPD enacts bottom-up: the container and the assemblies of the template move together.

The procedures on that one cardinality are the following.

| Procedure | Where it is the ordinary policy | What it computes |
|---|---|---|
| Step, or a single adjustment plus a cooldown | AWS simple and step scaling; Azure “increase/decrease count by” | A fixed delta, or a delta that depends on how far the alarm is breached. Azure also has “increase percent by” and “increase count to”, which are the relative and absolute adjustments |
| Target tracking | AWS target tracking; Azure metric rules aimed at a level; GCP MIG utilization target | The capacity that would bring a metric to a target. AWS describes it as a thermostat. The metric is required to move inversely with capacity: double the group, and CPU or requests per target should halve |
| Schedule | AWS scheduled actions; Azure schedule rules; GCP schedule-based autoscaling | At a time, set desired capacity, and often the minimum and the maximum as well, so the desired value is inside the limits |
| Forecast | AWS predictive scaling; GCP predictive autoscaling on CPU history; Azure predictive autoscale on VMSS | A capacity for a coming interval, from recent load. It is a schedule computed from history rather than written by the architect |

AWS states the composition rule when several of these are active. Each policy computes a desired capacity on its own, and the group’s desired capacity becomes the maximum of those values. Predictive scaling, once switched from forecast-only to forecast-and-scale, scales out when the forecast rises and does not scale in. Scale-in is left to a dynamic policy. The enacted integer is therefore the most generous of the scale-out recommendations. GCP’s autoscaler mode makes the same split explicit: `ON` applies the recommended size, `ONLY_SCALE_OUT` never applies a decrease, `OFF` still computes the recommendation and does not change the target size.

Target tracking has a performance reading a model can reproduce. For a utilization target, the desired size is the current size times the ratio of the measured value to the target, rounded up so the result does not undershoot. GCP documents this rounding on a MIG: a recommendation of 1.5 VMs becomes 2, and the achieved utilization may land below the target. Kubernetes uses the same ratio for a pod replica set,

\[
\text{desiredReplicas} = \lceil \text{currentReplicas} \times \frac{\text{currentMetric}}{\text{desiredMetric}} \rceil
\]

and, when several metrics are configured, takes the largest of the per-metric recommendations. A scale-down is skipped if any configured metric cannot be read. ECS service auto scaling states the availability bias in words: the service scales out if any target-tracking policy is ready to scale out, and scales in only if every such policy is ready to scale in.

A model that stores one integer action on one group can represent each of these procedures. A model that enacts every procedure as an independent edit of the architecture cannot. The cloud enacts one desired capacity, the maximum of the recommendations, inside the minimum and the maximum.

## Two levels, the replica and the machine separated

Kubernetes, Amazon ECS on EC2, Azure Kubernetes Service, and Google Kubernetes Engine split the baked unit into two controllers. The split is consistent across them, and the providers warn against putting a third controller on the same machines.

**The replica controller** changes the number of serving copies.

- Kubernetes Horizontal Pod Autoscaler changes the replica count of a Deployment, ReplicaSet, or similar, from CPU, memory, or custom metrics. It does not add nodes.
- ECS service auto scaling changes the desired task count of a service, by target tracking, step policies, scheduled actions, or a queue backlog. It does not change the Auto Scaling group.
- KEDA, as used on AKS and elsewhere, changes the same replica count from an external source such as a queue, and it can move the count between zero and one. From one upward it hands the decision to the Horizontal Pod Autoscaler.

If the scheduler can place the new pods or tasks on machines that already exist, the resource environment is unchanged. The system has a new replica, the allocation has a new placement, and the load balancer or the service has a new endpoint. That is the spare-capacity case. It is ordinary: the node pool is not full, the pod fits, no machine is added, and latency can still fall because the demand is divided.

If the scheduler cannot place them, the new replica stays pending. Kubernetes records the pod as unschedulable. The replica count has changed in the specification, and the serving count has not. A performance model that treats the desired replica count as the number of assemblies that are demanding CPU is ahead of the platform. The assemblies that count are the ones that are placed.

**The machine controller** does not watch the service metric. It watches the placement failure, or a capacity reservation that expresses the same fact.

- Cluster Autoscaler, on Kubernetes and as GKE and AKS ship it, scans for unschedulable pods and increases a node pool only when a new node of that pool could accept at least one of them. Scale-up is bounded by the pool’s minimum and maximum. GKE states that the decision uses pod resource requests, not the measured utilization of the nodes.
- Karpenter does the same job without a fixed node group: it reads the pending pods’ resource requests and constraints and launches machines that can hold them. It does not scale the pods. Its own documentation points pod scaling back to the Horizontal Pod Autoscaler, the Vertical Pod Autoscaler, or KEDA.
- ECS managed scaling on a capacity provider maintains a target reservation of the Auto Scaling group (`targetCapacity`). A value of 100 means the instances are expected to be fully used by tasks; a lower value keeps spare room. The group grows because tasks do not fit in the reservation, which is the ECS form of the pending pod.

Scale-in of machines is the dual. Cluster Autoscaler removes nodes that are empty, and nodes whose requested utilization is below a threshold when the pods on them can be moved elsewhere. Empty nodes may be removed in bulk. A node that still runs pods is drained one at a time, and it is not removed when a pod cannot be rescheduled or a disruption budget forbids it. GKE tells the reader not to enable Compute Engine MIG autoscaling on the instance group that backs a node pool. AKS tells the reader not to combine VMSS autoscale rules with the cluster autoscaler. Two machine controllers on one pool fight, because each believes it owns the desired capacity.

For a model, the two levels are two reactions with a fixed order, not two independent plants.

1. The replica procedure emits an integer. The system and the connectors change to that integer only for replicas that can be allocated. Replicas that do not fit are a demand for machines, not yet a change in served load.
2. The machine procedure emits the smallest addition of containers that makes those replicas allocatable, up to the pool maximum. Its observation is the unplaced demand, not the CPU of the service. When the replica procedure and the machine procedure are both in the viewpoint, the machine procedure’s input is the output of the placement check.
3. Removing a machine that hosts nothing leaves the system and the service’s performance unchanged. Removing a machine whose replicas are relocated is a change of allocation. Contention can rise. The replica count stays.

This is the top-down path of SPD, with the pending state made explicit. SPD’s transformation adds the containers in the same step as the replicas, using the density of the unit, so the result the solver sees is already placed. The cloud inserts a delay and a second controller between the two edits. A model that collapses them matches the architecture after both controllers have finished. A model that stops after the replica edit matches the pending interval, during which the extra replica does not serve. Both readings are real. The viewpoint has to say which one an analysis is using. The recommendation in the coupling note, that a service reaction includes the containers it needs, is the reading after both controllers have finished. It is the right default for a performance result. The pending interval is a delay on that reaction, not a different architecture.

## Queue workers

A worker pool is the case the clouds document most carefully, because a raw queue length is the wrong signal.

AWS’s SQS guidance defines the backlog per instance as the number of visible messages divided by the number of in-service instances, and the target as the acceptable latency divided by the average time to process one message. With a 10-second latency budget and 0.1 seconds per message, the target is 100 messages per instance. A target-tracking policy then changes the group size to hold that backlog per instance. A policy on the raw message count ignores how many workers already exist and overshoots while the queue drains.

KEDA encodes the same ratio as a target average value. For an average queue length of 10 messages per replica, a backlog of 25 is three replicas, by the ceiling of backlog over target. Activation is a separate threshold and applies only to the step between zero and one. If the activation threshold is above the scaling target, a backlog that would justify several replicas still leaves the deployment at zero until the activation value is crossed. The queue itself is not copied. The workers are.

On a VM scale set whose image is the worker, this policy is a baked-unit policy: each new instance is a new consumer and a new container. On Kubernetes it is a replica policy, and the nodes follow only if the new workers do not fit. The passive resource, the queue, stays one. The usage scenario that produces messages stays one. What the performance model must change is the number of consumers competing for that resource, and the containers those consumers are placed on. That is the competing-consumer reaction already sketched for the viewpoint.

## What the clouds do that is not a cardinality change

Some widely used actions are real and do not belong to a scalable group whose meaning is a count of replicas or hosts.

**Vertical pod autoscaling** changes the CPU or memory request of an existing pod, and optionally the limit. The replica count stays. In Palladio that is a change of the processing resource the assembly sees, or of the demand annotation, not a new assembly. When the update is applied by evicting the pod, the scheduler may fail to place it and the cluster autoscaler may add a node. The cardinality change, if any, is the machine reaction to a larger request. The vertical decision itself is outside the three patterns.

**Mixed instance types and instance weights** make the count a capacity unit rather than a copy of one container. An EC2 group with weighted instance types, or Karpenter choosing a machine per pending pod, does not clone the unit container. The new container can have a different processing rate. A homogeneous reaction mis-states the result. The view type can represent this only when the reaction names the resource type that appears. Until then, the honest scope is a group whose template is one container, which is the case the launch template, the MIG instance template, and a single Kubernetes node pool already are.

**A function platform** (Lambda concurrency, Cloud Run, a container service that hides the nodes) exposes a concurrency or instance count and no resource environment the architect edits. The performance effect of adding concurrency is real, including the cold start on the step from zero. The host reaction is not in the model. A viewpoint can record the replica cardinality and leave the resource environment invariant because the platform, not the architect, owns it. That invariant has to be written down, or a later analysis will look for a container that was never part of the architecture.

**Forecast-only and autoscaler-off** compute a recommended size and do not apply it. They are not enactments. They are useful as a procedure that has run and produced an integer the filter then drops. They are not a third kind of architectural edit.

**Cooldowns, stabilization windows, and disruption budgets** do not choose a different edit. They delay or refuse the edit the procedure already chose. The Horizontal Pod Autoscaler, by default, applies a scale-up immediately and, on scale-down, uses the highest recommendation from the last 300 seconds. It also limits how fast the count may move, by default at most doubling or adding four pods in a short period on the way up. AWS simple scaling waits for a cooldown before the next adjustment. GCP scale-in controls limit how far the recommended size may fall at once. A model that applies the decided integer in the same instant will not reproduce the slow scale-in these platforms exhibit. The constraint belongs on the policy. It does not change which Palladio elements the reaction rewrites once it is allowed to run.

Boot and registration are a second delay of the same kind. AWS predictive scaling can start instances before the forecasted hour so they are in service when the load arrives. During launch, the desired capacity and the in-service capacity differ. ECS service auto scaling uses the running task count, not the desired count, as the base of the next calculation, so a decision that the cluster cannot yet place does not compound. The architectural reaction is fixed when the integer is accepted. The moment the new replica contributes capacity is later. Collapsing the two makes every policy look faster than the platform it is meant to represent.

## What a model should take from this

The clouds support the coupling in the companion note, and they add four constraints on it.

1. The target type fixes the architectural edit. A policy on a baked scale set edits containers and the replicas inside the template together. A policy on a pod or task replica edits the system and the allocation, and edits containers only through the placement failure. A policy on a node pool edits containers in response to unplaced replicas, and relocates those replicas rather than inventing new ones. A queue policy edits the number of consumers and leaves the queue in place. The procedure, whether it is a threshold, a target-tracking law, a schedule, or a forecast, does not choose among these edits.
2. Several procedures on one group produce one integer. The enacted value is the maximum of the scale-out recommendations, clamped to the group’s minimum and maximum, and scale-in waits until the procedures that are allowed to scale in agree. This is the composition the platforms actually run. A composite that fires every procedure as its own edit of the architecture has no counterpart in these systems.
3. The observation has to be one the chosen law can use. Target tracking needs a signal that falls as the cardinality rises: utilization, requests per replica, backlog per worker. A response time can be the reward of a learner or the threshold of a step rule. It is a poor target-tracking signal unless the model is prepared to show that the response time moves inversely with the replica count. The platform vendors state this requirement because the control law is otherwise unjustified. A viewpoint that pairs any metric with any procedure will accept policies no cloud operator would trust and no Palladio result would interpret cleanly.
4. Delays and refusals are filters on a determined reaction. Cooldown, stabilization, a disruption budget, a pool maximum, and the time until a launched instance is in service decide whether and when the reaction runs. They do not decide what it does to the system, the allocation, and the resource environment.

The cases in which one side moves without the other, and the result is still a performance result, are the cases the platforms operate every day. A replica is added and a machine is not, because the node had room. A machine is added and the replica count is not, because replicas were pending or because they were spread onto the new machine from crowded nodes. A machine is removed and the service is unchanged, because the machine was empty. A worker pool changes and the request-path replicas do not, because they do not share a queue. In every one of these, the allocation after the step is still complete: every replica that is supposed to be serving has a machine, and every machine that was added received a replica or a relocated replica. The action the platforms refuse to treat as the steady state is the one the model should also refuse: a replica that remains pending, or a machine that remains empty, presented as the architecture whose performance is being claimed.

## Sources

- Amazon EC2 Auto Scaling: dynamic scaling (target tracking, step, simple), scheduled scaling, predictive scaling, launch templates, SQS backlog per instance. AWS documentation, “Dynamic scaling for Amazon EC2 Auto Scaling”, “Scheduled scaling”, “How predictive scaling works”, “Scaling policy based on Amazon SQS”.
- Amazon ECS: service auto scaling (target tracking, step, schedule, SQS) and capacity-provider managed scaling (`targetCapacity`, `CapacityProviderReservation`). AWS documentation, “Automatically scale your Amazon ECS service”, “Use a target metric to scale Amazon ECS services”, “Automatically manage Amazon ECS capacity with cluster auto scaling”.
- Azure Virtual Machine Scale Sets autoscale: schedule, metric rules, count-by, percent-by, and count-to adjustments, predictive autoscale. Microsoft Learn, “Overview of autoscale with Azure Virtual Machine Scale Sets”.
- Azure Kubernetes Service: cluster autoscaler on VMSS node pools, and the warning not to combine it with VMSS autoscale; KEDA for queue and event scaling, including scale to zero, and the warning not to attach a second Horizontal Pod Autoscaler to a workload KEDA already scales. Microsoft Learn, “Cluster autoscaling in AKS”, “AKS scaling overview”, “KEDA in AKS”.
- Google Compute Engine: MIG autoscaling from a utilization target, schedule, predictive CPU, modes `ON`, `ONLY_SCALE_OUT`, and `OFF`, scale-in controls. Google Cloud documentation, “Autoscaling groups of instances”, “Understand autoscaler decisions”.
- Google Kubernetes Engine: cluster autoscaler per node pool on unschedulable pods and resource requests; the warning not to enable MIG autoscaling on GKE node pools; Horizontal Pod Autoscaler as a change of pod count, not of node count. Google Cloud documentation, “About GKE cluster autoscaling”, “Horizontal Pod autoscaling”.
- Kubernetes: Horizontal Pod Autoscaler formula and the maximum across metrics; stabilization window (scale-down default 300 seconds) and velocity policies. Kubernetes documentation, “Horizontal Pod Autoscaling”. Cluster Autoscaler FAQ: cooperation with the Horizontal Pod Autoscaler, unschedulable pods as the scale-up signal, scale-down of empty and underutilized nodes. Karpenter concepts and FAQ: node autoscaler, not a pod autoscaler.
- KEDA: activation threshold for the step between zero and one, and the Horizontal Pod Autoscaler target for the step from one to N. KEDA documentation, “Scaling Deployments” and the ScaledObject reference.
- Companion: `VIEWPOINT-PALLADIO-COUPLING.md`.
