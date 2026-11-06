# Student handout — Bachelor thesis proposal  
## Scalability plots & elasticity characterization for personalized AI architectures

**Audience:** student starting / presenting this thesis  
**Context:** Palladio Elasticity 2.0 · SimOxide · PersonaRAG-style systems  
**Companion reading (in this folder):**

| Document | Use it for |
|----------|------------|
| [FROM-EXISTING-WORK-TO-THESIS.md](FROM-EXISTING-WORK-TO-THESIS.md) | How existing repo work connects to the thesis |
| [thesis-scope-personalized-ai-elasticity.pdf](thesis-scope-personalized-ai-elasticity.pdf) | Formal scope, RQs, timeline |
| [thesis-ideas-mindmap.html](thesis-ideas-mindmap.html) | Interactive map of ideas / papers / RQs |
| [PersonalizedAI-graph.html](PersonalizedAI-graph.html) | Architecture + policies + config sketch |
| [QUIRKS-ELASTICITY.md](QUIRKS-ELASTICITY.md) | Simulator / language limits (validity) |

---

# Part A — What you are signing up for

## A.1 One-paragraph topic

Modern personalized AI systems (chat + RAG retrieval + embedding/memory pipelines) comprise **several scalable groups** in the software architecture: GPU hosts, vector stores, API gateways, retrievers, background workers. Each group can be an independent **scaling target** with its own elasticity policy. Industry and research evaluate this on real GPU clusters; **this thesis** instead uses **model-based simulation (SimOxide + Palladio Elasticity)** to produce **scalability plots** and an **elasticity characterization** of such architectures *early*, before full deployment. The core experiment is a PersonaRAG miniature: one infrastructure group (GPU ASG) and one application/workload group (embedding workers), comparing independent policies vs a simple coupling rule.

## A.2 Working title

**Simulation-based scalability plots and elasticity characterization of personalized AI architectures**

*Subtitle:* A SimOxide study of multi-target control on a PersonaRAG miniature (GPU hosts × embedding workers)

## A.3 Research questions (memorize these)

1. **RQ1 (plot):** Which operating points in infra × workload space does the miniature reach under given workloads and controllers, and how do SLO / cost / stability attach to those points?  
2. **RQ2 (interference):** Where does independent control look worse than a single coupling rule on that plot?  
3. **RQ3 (transfer):** What transfers as guidance to the *full* PersonaRAG architecture, and what stays specific to GPU↔embed coupling?  
4. **RQ4 (validity):** Which SimOxide / Elasticity gaps limit how far we can claim metamodel semantics vs simulator behaviour?

## A.4 What already exists (you do not start from zero)

- **Elasticity 2.0** metamodel (successor ideas to SPD 1.0): scalable groups, bindings, reactive/scheduled/learning policies  
- **PersonaRAG example** (`.elasticity` + interactive HTML graphs)  
- **Quirk map** documenting what the language allows vs what the runtime still struggles with  
- **Illustrative configuration plot** (HTML Tab 3) — *sketch only*; your job is to fill it with **simulation measurements**

## A.5 What you will deliver

1. Thesis PDF  
2. Reduced SimOxide models + reproducible experiment configs  
3. **Measured scalability plot(s)** (CSV + figures)  
4. Written elasticity characterization of PersonaRAG (full map described; core pair simulated)  
5. Short validity / quirks discussion  

**Out of scope:** reimplementing vLLM autoscalers; simulating all seven PersonaRAG scalable groups as mandatory; inventing new RL algorithms; fixing every SPD quirk in the engine.

## A.6 Success criterion (for you and your supervisor)

Someone can point to: (1) a **simulation-derived** scalability plot, (2) a clear **elasticity characterization**, (3) an honest account of **what the plot does and does not claim**.

---

# Part B — Mini story for a 15-minute proposal talk

Use this as a **script skeleton**. Total ≈ 15 minutes. Leave ~2 minutes for questions if the slot is strictly 15; if you have 15 + Q&A, use the full 15 for the talk.

### Suggested slide count: 10–11 slides (not 20)

| # | Slide title | Time | What you say (story) |
|---|-------------|------|----------------------|
| 1 | Title | 0:30 | Name, title, supervisors, “personalized AI + model-based elasticity” |
| 2 | The everyday story | 1:30 | See **B.1** — hook |
| 3 | Why this is hard | 1:30 | Multi-target, shared GPUs, bad default metrics |
| 4 | Gap & niche | 1:30 | Clusters vs architecture models |
| 5 | What exists already | 1:30 | Elasticity 2.0 + PersonaRAG example (show graph if possible) |
| 6 | Research goal & RQs | 2:00 | Goal + RQ1–RQ4 in one slide |
| 7 | Method sketch | 2:00 | Two scalable groups, C0/C1, three workloads, SimOxide → plot |
| 8 | Expected artefact | 1:30 | Show Tab 3 as “today sketch → tomorrow measured” |
| 9 | Related work (light) | 1:00 | Chiron / RAGPerf / K8s practice — one line each |
| 10 | Plan & risks | 1:30 | 6-month sketch + main risk (mixed-target support) |
| 11 | Summary / ask | 0:30 | Closing sentence + “happy to take questions” |

**Timing tip:** put a phone timer on; if Slide 3 runs long, cut Slide 9 first.

---

## B.1 The mini story (speak this almost verbatim)

### Opening hook (Slide 2) — ~90 seconds

> Imagine a personalized assistant. A user asks a question. Behind the scenes, a **GPU** runs the language model, a **retriever** fetches private and corpus context, a **reranker** sorts passages, and in the background **workers** embed new documents and update the user’s memory.  
>  
> When traffic spikes, each of these pieces may scale on its own: more GPUs, more workers, more replicas. That sounds flexible — but they share iron. If embedding workers flood the same GPUs the chat model needs, “smart” local scaling can make the **global** system slower and more expensive.  
>  
> Industry measures this on real clusters. I want to understand it **earlier**, with an **architecture model** and **simulation**, so we can characterize how such a system elastically behaves before we burn GPU budget.

### Problem (Slide 3)

> Personalized AI is not one autoscaler. It is an architecture with several **scalable groups** — infrastructure pools, service replicas, competing consumers — each an independent **scaling target** with its own policy. Default signals like raw GPU utilisation are often **lagging** or misleading. Co-location creates **interference** that a single-target model never sees.

### Gap (Slide 4)

> Recent work (LLM autoscaling, RAGPerf-style benchmarks) evaluates serving stacks on hardware. Palladio / Elasticity can express multi-target policies, and we already have a PersonaRAG example — but we do **not** yet have **simulation-backed scalability plots** that characterize such architectures. That is the gap I address.

### Existing foundation (Slide 5)

> This thesis builds on Elasticity 2.0 (a redesign of SPD) and a synthetic **PersonaRAG** model with seven scalable groups and mixed policies. The interactive graphs explain policies, Palladio bindings, and a **hand-drawn** configuration space. My contribution starts where the drawing ends: **measure** that space with SimOxide.

### Goal & RQs (Slide 6)

> **Goal:** simulation-based **scalability plots** and an **elasticity characterization** of personalized AI architectures.  
>  
> **RQ1:** which points do we reach?  
> **RQ2:** does independent control hurt vs a coupling rule?  
> **RQ3:** what transfers to the full architecture?  
> **RQ4:** what must we not overclaim because of simulator limits?

### Method (Slide 7)

> I will **describe** the full PersonaRAG map, but **simulate** a focused pair: GPU inference ASG and embedding-index workers — because they couple through allocation.  
>  
> Two controllers: **C0** independent reactive policies; **C1** the same plus one coupling guard (workers scale out only with enough GPU headroom).  
> Three workloads: steady, ingest burst, decode-heavy.  
> Metrics: cardinality on both axes, SLO proxy, cost proxy, oscillation.  
> Output: a measured infra × workload plot.

### Artefact preview (Slide 8)

> Today’s HTML Tab 3 shows *plausible* configs. The thesis figure will show *reached* configs, with SLO/cost annotations — the difference between a storyboard and an experiment.

### Related work in one breath (Slide 9)

> Chiron and similar systems motivate multi-signal, SLO-aware LLM autoscaling. RAGPerf motivates stage-wise RAG bottlenecks. Cloud guides warn against util-only scaling. I use that as **vocabulary and motivation**; my method is **model-based simulation**, not a new cluster autoscaler.

### Plan & risks (Slide 10)

> Months 1–2: freeze scalable groups and coupling rule; SimOxide hello-world.  
> Month 3: first measured plot.  
> Months 4–5: full campaign, characterization, quirks/validity.  
> Month 6: write-up.  
>  
> Main risk: mixed-target support in the simulator. Fallback: explicit coupling in the experiment harness, documented as a limitation — the research questions remain answerable.

### Close (Slide 11)

> In short: personalized AI scales as a **software architecture with multiple scalable groups**. I will characterize that architecture with **Elasticity models** and **SimOxide**, and deliver **scalability plots** that make interference and operating regimes visible. Thank you — questions welcome.

---

## B.2 Backup answers (if asked)

**Q: Why not simulate all seven scalable groups?**  
A: BSc scope. Full map for characterization; two-group core for causal clarity on interference. Extending scalable groups is future work.

**Q: Why SimOxide, not Kubernetes?**  
A: We want *architecture-level* prediction and controlled comparison of policies/couplings, tied to Palladio/Elasticity — complementary to cluster benchmarks.

**Q: Is Tab 3 already a result?**  
A: No. It is a design sketch. Results are measured points from simulation campaigns.

**Q: What is Elasticity vs SPD?**  
A: SPD 1.0 is the older scaling-policy language; Elasticity 2.0 generalizes scalable groups and decision procedures and allows mixed targets more cleanly — with open runtime questions documented in our quirks note.

**Q: Will you invent a new autoscaler?**  
A: No. I compare independent vs one simple coupling rule and characterize behaviour.

---

## B.3 Demo plan for the talk (optional, +30–60 s)

If a projector/browser is available:

1. Open `PersonalizedAI-graph.html` → Tab 1 (policies) for 15 s  
2. Tab 2 (Palladio mapping / independence) for 15 s  
3. Tab 3 (config sketch) → say: “this becomes measured in the thesis”

Do **not** live-demo SimOxide in the proposal talk unless rehearsed cold.

---

# Part C — First two weeks checklist

- [ ] Read `FROM-EXISTING-WORK-TO-THESIS.md` once end-to-end  
- [ ] Click through `PersonalizedAI-graph.html` (all three tabs)  
- [ ] Skim `QUIRKS-ELASTICITY.md` (mixed targets + Q1/Q2/Q9/Q15)  
- [ ] Rehearse Part B talk aloud once with a timer  
- [ ] Write down your frozen C1 rule (one sentence) and get supervisor OK  
- [ ] Locate SimOxide repo / run instructions with your advisor  

---

# Part D — Slide text you can copy-paste

### Slide 1 — Title
- Title of thesis  
- Your name · advisors · date  
- Keywords: Palladio, Elasticity, SimOxide, RAG, scalability plots  

### Slide 2 — Story
- Personalized assistant = LLM + retrieve + rerank + background embed/memory  
- Many parts scale independently  
- Shared GPUs → local wins, global pain  

### Slide 3 — Problem
- Multi-target elasticity  
- Misleading metrics (e.g. GPU util alone)  
- Interference under co-location  

### Slide 4 — Gap
- Cluster benchmarks: rich, late, expensive  
- Architecture models: early, controllable  
- Missing: measured scalability plots for PersonaRAG-like Elasticity models  

### Slide 5 — Foundation
- Elasticity 2.0 (SPD successor concepts)  
- PersonaRAG example + interactive graphs  
- Quirks map (validity)  

### Slide 6 — Goal & RQs
- Goal: plots + characterization via simulation  
- RQ1 plot · RQ2 interference · RQ3 transfer · RQ4 validity  

### Slide 7 — Method
- Describe full PersonaRAG / simulate GPU × embed workers  
- C0 independent vs C1 coupled  
- 3 workloads → SimOxide → plot points  

### Slide 8 — Artefact
- Sketch (today) → measured plot (thesis)  
- Axes: infrastructure scale × workload scale  

### Slide 9 — Related work
- LLM autoscaling (multi-signal, SLO)  
- RAGPerf (stage bottlenecks)  
- K8s/vLLM practice (queue/TTFT ≠ util)  

### Slide 10 — Plan & risks
- 6-month phases  
- Risk: mixed-target runtime → documented fallback  

### Slide 11 — Summary
- Multi-target personalized AI  
- Model-based scalability plots  
- Clear claims + clear limits  

---

*Handout version for student use. For the deeper “why extend what” narrative, prefer FROM-EXISTING-WORK-TO-THESIS.md; for formal scope, prefer the scope PDF.*
