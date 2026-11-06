# Pattern specification sidecars

The Ecore catalog (`*.elasticitycatalog`) is **thin**: `patternId`, roles, default cardinality.

Each well-known pattern also has a **`.patternspec.md`** sidecar (pointed to by `PatternDefinition.specRef`) that holds analysis-composable semantics — the AT-style split between language and completions:

| Section | Purpose |
|---------|---------|
| **Structure** | OCL-style well-formedness beyond required/optional |
| **Enactment** | Structural rewrites for scale-out / scale-in (`PatternHandler` contract) |
| **Analysis** | QoS / completion hooks for Palladio-style joint analysis |
| **Composition** | `provides` / `assumes` / `uses` / `conflicts` with other `patternId`s |

Runtime lookup: `Registry.lookup(patternId)` loads handler + optional spec metadata. Unknown `patternId` → fail closed.
