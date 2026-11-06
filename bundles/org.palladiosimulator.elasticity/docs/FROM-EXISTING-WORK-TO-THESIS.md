# From what you built to a coherent thesis story

This note explains **in plain language** how the Elasticity 2.0 / PersonaRAG work you already have connects to the bachelor-thesis goal, the recent LLM/RAG research, and the extensions that still make sense. It is meant to reduce confusion between “metamodel engineering”, “nice HTML graphs”, and “research questions”.

Companion artefacts:

- Examples & graphs: `PersonalizedAI.elasticity`, `PersonalizedAI-graph.html`, `CloudNativeShop-graph.html`
- Language status: `QUIRKS-ELASTICITY.md`, `REDESIGN.md`
- Scope plan / PDF: `thesis-scope-personalized-ai-elasticity.pdf`
- Idea map: `thesis-ideas-mindmap.html`

---

## 1. What you already have (three layers)

Think of your work so far as **three layers**. Mixing them up is the usual source of confusion.

### Layer A — Language (Elasticity 2.0)

You redesigned SPD so that elasticity is no longer “one rigid target type + one trigger/adjustment policy”, but:

- a **scalable group** (`ScalableGroup`): architectural elements whose **cardinality** (hosts or replicas) can change,
- attached to the architecture model via a **binding** (resource-container template, assembly context, or competing-consumer binding),
- steered by a **decision procedure** / elasticity policy (reactive, scheduled, learning),
- with **constraints** (group size, cooldown, thrashing).

**Why that matters for research:** the language now *allows* several scalable groups of different kinds in one architecture (infrastructure pools, service replicas, consumer pools). SPD historically discouraged or forbade that mix. So Elasticity 2.0 opens a research question that SPD closed by construction: *what happens when those scalable groups are controlled by independent policies?*

### Layer B — Examples & pictures (CloudNativeShop, PersonaRAG)

You instantiated that language on two stories:

1. **CloudNativeShop** — classic cloud shop (ASG, cache, web, payment, workers).
2. **PersonalizedAI / PersonaRAG** — LLM + RAG style system (GPU hosts, vector hosts, gateway, retriever, reranker, memory ingest, embed workers).

The HTML graphs are **explanations of the model**, not experimental results:

| Tab | What it is | What it is *not* |
|-----|------------|------------------|
| Policies → targets | Who controls whom | A simulation outcome |
| Palladio mapping | Which PCM elements bind into which scalable group | Proof that runtime placement works |
| Configuration space | *Plausible* size combinations you sketched | Measured behaviour under load |

**Why that matters:** Tab 3 looks like a research plot, but today the points are **hand-chosen scenarios**. The thesis turns that sketch into **points produced by SimOxide**.

### Layer C — Honesty about the runtime (`QUIRKS-ELASTICITY.md`)

You mapped SimOxide/Slingshot SPD quirks onto Elasticity. Important takeaway in one sentence:

> The metamodel can *say* “mixed scalable groups + independent policies”; the simulator / transformations may not yet *fully enact* that story.

**Why that matters:** any thesis that uses SimOxide must treat results as **behaviour under stated assumptions**, and discuss quirks (especially mixed targets, cooldown/thrashing, multi-policy timing) as threats to validity — not as footnotes you ignore.

---

## 2. The one-sentence research goal

**Goal:** Use simulation to build **scalability plots** and an **elasticity characterization** of personalized AI (PersonaRAG-like) architectures.

Unpacking the jargon:

| Phrase | Meaning in your project |
|--------|-------------------------|
| **Personalized AI architecture** | The PersonaRAG-style system: chat/LLM path + retrieval/rerank + async memory/embedding pipelines |
| **Elasticity characterization** | A structured description: which scalable groups exist, how they scale, which metrics should drive them, how they couple, which operating regimes are healthy/costly/unstable |
| **Scalability plot** | A figure where each point is a **simulated** operating configuration; axes show how much infra vs how much workload capacity you ended up with; colour/size can show SLO, cost, oscillation |
| **Based on simulations** | SimOxide runs — not only drawings, not only cluster measurements from other papers |

So the thesis is **not** “invent Elasticity 2.0” (you largely did that) and **not** “beat vLLM on a GPU cluster”. It is: **early, model-based understanding of how such an architecture scales when elasticity policies run**.

---

## 3. How recent research fits (without stealing your topic)

Recent papers measure **real** LLM/RAG stacks. You will **cite** them for metrics, stage structure, and motivation. You will **not** reimplement them.

### What they teach you (usable ideas)

1. **Do not scale LLM serving on GPU utilisation alone**  
   Practice (K8s/vLLM) and papers (e.g. TokenScale, Chiron) treat queue depth, TTFT, and similar as better signals.  
   → In your thesis, a **util-only GPU policy** is a legitimate *naive baseline* (C0), not “best practice”.

2. **RAG is a pipeline of stages, not one service**  
   RAGPerf and related work break systems into embed / index / retrieve / rerank / generate, each with different bottlenecks.  
   → That is exactly why PersonaRAG has **several ScalableGroups**. Your characterization chapter can follow those stages even if you only *simulate* two scalable groups.

3. **Autoscaling is increasingly multi-controller**  
   Prefill vs decode, interactive vs batch, operator-level scaling — many controllers on one system.  
   → Elasticity’s “one policy per scalable group” + `AllowMixedTargets` is the **architectural** version of that idea. Your interference question asks whether independent controllers hurt when scalable groups share hosts.

### What they do *not* replace

They do not give you:

- a Palladio/Elasticity model of PersonaRAG,
- a SimOxide campaign design,
- a plot method tied to `ScalableGroup` cardinalities,
- a quirk-aware validity discussion for model-based claims.

That is your niche.

---

## 4. What should be extended — and why

Extensions are ordered: **must → should → nice**.

### Must extend (core of the thesis)

#### E1 — From illustrative Tab 3 to a **measured** scalability plot

**Today:** points like “baseline”, “chat peak”, “night rebuild” are authored by hand.  
**Extend:** run SimOxide; each successful campaign becomes a point `(infra scale, workload scale)` plus SLO/cost/stability attributes.

**Why relevant:** this is the main scientific artefact. Without it, the thesis is “we drew a nice architecture”. With it, you have **evidence** about reachable operating regions under elasticity control.

#### E2 — Shrink simulation to a **two-group slice**, keep the full map as characterization

**Today:** PersonaRAG has seven groups (good for storytelling, heavy for a BSc experiment).  
**Extend:**

- **Describe** all seven (characterization).
- **Simulate** primarily: `GpuInferenceASG` × `EmbeddingIndexWorkers` (infra × consumer pool).

**Why relevant:** you keep the personalized-AI story, but experiments stay finishable. Literature (RAGPerf) already justifies talking about the other stages without simulating every one.

#### E3 — Compare **independent** vs **coupled** control (C0 vs C1)

**Today:** the `.elasticity` file assumes scalable groups are independent (each policy targets one group).  
**Extend:** same miniature with one extra rule, e.g. “workers may scale out only if GPU headroom is enough”.

**Why relevant:** this is how you connect Layer A (`AllowMixedTargets`) to a research claim. Independent multi-target control is what the language encourages; coupling is what systems papers imply is often needed. The plot should show *where* independence hurts.

#### E4 — Validity chapter using your quirks map

**Today:** `QUIRKS-ELASTICITY.md` is engineering documentation.  
**Extend:** promote it to a thesis chapter/section: which results are metamodel claims vs SimOxide behaviour.

**Why relevant:** supervisors in model-based performance expect threats to validity. You already have the checklist.

### Should extend (strengthens story, still BSc-sized)

#### E5 — Metric vocabulary aligned with LLM/RAG papers

Annotate plot points with proxies inspired by the literature (even if abstracted in SimOxide):

- interactive/path latency or TTFT-like proxy for “user waiting”,
- queue age for ingest/embed,
- scale operations / time for stability.

**Why relevant:** reviewers will recognise the metrics; your plot becomes comparable *in language* to Chiron/RAGPerf-style evaluations, even though the method is simulation.

#### E6 — Workload scenarios with literature rationale

Keep three scenarios, but justify them from research/practice:

| Scenario | Story | Literature hook |
|----------|--------|-----------------|
| Steady | Normal ingest + light chat side-load | baseline |
| Ingest burst | Embedding queue spike | RAGPerf update/query mix; batch ingest |
| Decode-heavy | GPU already busy | TokenScale/Chiron interactive load; util lag |

**Why relevant:** scenarios stop looking arbitrary.

### Nice to have (only if time)

#### E7 — Update `PersonalizedAI-graph.html` Tab 3 with measured points  
#### E8 — Short “bridge” discussion: what RAGPerf would measure on iron vs what your plot predicts early  
#### E9 — Optional metric-adequacy experiment (util vs queue-oriented infra signal)

---

## 5. How the research questions hang together

Read them as a single story, not four disconnected bullets.

```text
RQ1  What operating points does the PersonaRAG miniature reach?
        ↓  (plot fills up)
RQ2  Does independent multi-target control mess up those points vs a coupling rule?
        ↓  (interpret the plot)
RQ3  What of that can we say about the *full* PersonaRAG architecture?
        ↓  (transfer, with humility)
RQ4  What must we *not* claim because of SimOxide/Elasticity limits?
```

| RQ | Extends which existing piece? |
|----|-------------------------------|
| RQ1 | Tab 3 config space + SimOxide |
| RQ2 | AllowMixedTargets + Palladio mapping “allocation ≠ membership” |
| RQ3 | Full PersonalizedAI example + RAGPerf stage view |
| RQ4 | QUIRKS-ELASTICITY.md |

Optional RQ-Metric (“is util a bad signal here too?”) is a **stretch** that leans on TokenScale/K8s guidance; do not block the thesis on it.

---

## 6. Potential papers — how they relate to *your* repo (not a second PhD)

These are **spin-offs from the same work**, at different ambition levels.

| Paper idea | Depends on | Closest existing artefact |
|------------|------------|---------------------------|
| **A. Model-based scalability plots for personalized AI** | RQ1 results | PersonaRAG + Tab 3 method |
| **B. Interference under mixed ScalableGroups** | RQ2 + RQ4 | AllowMixedTargets + C0/C1 |
| **C. From SPD quirks to Elasticity 2.0** | Docs you already wrote | REDESIGN + QUIRKS (+ light case) |
| **D. Bridging RAGPerf stages and Elasticity scalable groups** | Characterization + lit | PersonaRAG map + ObservationSpecs |

For the bachelor thesis itself: deliver **A’s artefact** (the plot + characterization) with **B** as the analytical spine and **C/D** as related-work / outlook — not four separate theses.

---

## 7. One coherent narrative you can tell a supervisor

> We extended Palladio’s SPD into Elasticity 2.0 so architectures can declare several scalable groups (infrastructure pools, service replicas, competing consumers) with separate policies. We illustrated this on a personalized AI / RAG architecture. Recent systems research shows that real LLM/RAG stacks are also multi-stage and multi-controller, and that naive utilisation-based scaling is often inadequate — but that work evaluates GPU clusters, not architecture models. **This thesis uses SimOxide to turn our PersonaRAG model into measured scalability plots and an elasticity characterization**, focusing on a GPU scalable group and an embedding-worker scalable group that share hosts. We compare independent policies with a simple coupling rule, and we discuss how far the results are limited by known SPD/Elasticity simulator gaps.

If that paragraph makes sense, the mind map and literature list are just **detail under it**.

---

## 8. What *not* to extend (scope guards)

To avoid drowning:

- Do **not** require simulating all seven PersonaRAG scalable groups.
- Do **not** reimplement TokenScale/Chiron/RAGPerf.
- Do **not** treat learning (Fuzzy Q / SARSA) as mandatory for the core campaign.
- Do **not** wait for a full Elasticity→production Slingshot port before asking RQs.
- Do **not** confuse HTML graph edges with experimental evidence.

---

## 9. Practical next steps (when you start executing)

1. Freeze the two-group miniature + C1 rule (θ or headroom).  
2. Get a SimOxide hello-world that logs cardinalities over time.  
3. Define how a run becomes a plot point (aggregation window, SLO proxy).  
4. Run C0/C1 × three workloads × replications.  
5. Write characterization of full PersonaRAG using RAGPerf stages + your graph.  
6. Fill RQ4 from `QUIRKS-ELASTICITY.md` while results are fresh.

---

## 10. Glossary (short)

| Term | Plain meaning |
|------|----------------|
| Scalable group (`ScalableGroup`) | Architectural scaling target: hosts or replicas whose count elasticity can change |
| Scaling target | Same idea in SPD terms (`TargetGroup`); policy applies to one scalable group |
| Binding | How the scalable group attaches to PCM (containers, assemblies, queues) |
| Policy / DecisionProcedure | Control law that decides scale-out / scale-in |
| Allocation coupling | Assemblies *deployed on* containers that another group scales — shared resources, not shared group membership |
| Scalability plot | Map of reached (infra size, workload size) configurations |
| Characterization | Structured description of how the architecture elastically behaves |
| C0 / C1 | Independent policies vs one coupling guard |

---

*If something in the mind map still feels disconnected, map it back to a section here: Layer A/B/C → Goal → Extension E1–E4 → RQ1–RQ4.*
