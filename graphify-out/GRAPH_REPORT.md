# Graph Report - MyLinks  (2026-12-02)

## Corpus Check
- 22 files · ~7,228 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 15 file(s) not represented in the graph (top: .xml 7, .properties 3, (none) 1)

## Summary
- 145 nodes · 174 edges · 15 communities (7 shown, 8 thin omitted)
- Extraction: 91% EXTRACTED · 7% INFERRED · 1% AMBIGUOUS · INFERRED: 13 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- Product Spec & Roadmap
- M0 Scaffold & Shared Entry
- AGENTS.md — MyLinks
- Cross-Platform Tests
- Expect/Actual Platform Layer
- Android Entry Point
- SPRINTS.md — MyLinks Progress Tracker
- MyLinks — Session Report
- LEARNING.md — Concept Ledger

## God Nodes (most connected - your core abstractions)
1. `MyLinks` - 22 edges
2. `AGENTS.md — MyLinks` - 14 edges
3. `SPRINTS.md — MyLinks Progress Tracker` - 12 edges
4. `MyLinks — Session Report` - 9 edges
5. `App()` - 8 edges
6. `Platform` - 7 edges
7. `Teaching model — "I do → we do → you do"` - 7 edges
8. `KMP + Compose Multiplatform Architecture` - 7 edges
9. `Greeting` - 5 edges
10. `Obsidian-Native ZIP Export` - 5 edges

## Surprising Connections (you probably didn't know these)
- `MainActivity` --implements--> `KMP + Compose Multiplatform Architecture`  [INFERRED]
  androidApp/src/main/kotlin/org/amrg2/mylinks/MainActivity.kt → PROJECT.md
- `Platform` --implements--> `KMP + Compose Multiplatform Architecture`  [INFERRED]
  shared/src/commonMain/kotlin/org/amrg2/mylinks/Platform.kt → PROJECT.md
- `main()` --implements--> `KMP + Compose Multiplatform Architecture`  [INFERRED]
  desktopApp/src/main/kotlin/org/amrg2/mylinks/main.kt → PROJECT.md
- `App()` --implements--> `KMP + Compose Multiplatform Architecture`  [INFERRED]
  shared/src/commonMain/kotlin/org/amrg2/mylinks/App.kt → PROJECT.md
- `Greeting` --conceptually_related_to--> `M0 Foundation`  [INFERRED]
  shared/src/commonMain/kotlin/org/amrg2/mylinks/Greeting.kt → PROJECT.md

## Import Cycles
- None detected.

## Hyperedges (group relationships)
- **MyLinks v1 Roadmap Milestones** — project_m0_foundation, project_m1_organizing, project_m2_metadata, project_m3_rules, project_m4_export [EXTRACTED 1.00]
- **Sync-Ready Architecture** — project_offline_first, project_sync_invariants, project_data_model, project_sync_server [INFERRED 0.85]

## Communities (15 total, 8 thin omitted)

### Community 0 - "Product Spec & Roadmap"
Cohesion: 0.16
Nodes (15): Bookmark / Folder / Tag Data Model, Environment Setup Session, Obsidian-Native ZIP Export, Tiered Import Validation, M1 Organizing Core, M2 Metadata and Images, M3 Rules Engine, M4 Export, Import, Sharing (+7 more)

### Community 1 - "M0 Scaffold & Shared Entry"
Cohesion: 0.14
Nodes (9): main(), KMP + Compose Multiplatform Architecture, M0 Foundation, iOS App Target, KMP Wizard Scaffold, Gradle Run and Test Commands, App(), Greeting (+1 more)

### Community 2 - "AGENTS.md — MyLinks"
Cohesion: 0.10
Nodes (20): AGENTS.md — MyLinks, Demo mode (`new` concepts), Docs you maintain, Editing & pace, Explanation rules, Fading rule, Git, Guided mode (`practicing` concepts) (+12 more)

### Community 3 - "Cross-Platform Tests"
Cohesion: 0.19
Nodes (3): SharedLogicAndroidHostTest, SharedCommonTest, SharedLogicDesktopTest

### Community 5 - "Expect/Actual Platform Layer"
Cohesion: 0.31
Nodes (6): AndroidPlatform, getPlatform(), getPlatform(), Platform, getPlatform(), JVMPlatform

### Community 12 - "SPRINTS.md — MyLinks Progress Tracker"
Cohesion: 0.15
Nodes (12): Conventions, 💤 Parking Lot (post-v1 — not sprints yet), Scope lock (2026-12-02), SPRINT 0 — Setup & Ground Rules ✅ DONE, SPRINT 1 — Skeleton & Data Foundation 🔨 ACTIVE, SPRINT 2 — Minimal Shared UI ⏭️ NEXT, SPRINT 3 — Metadata & Preview Images 💤 LATER, SPRINT 4 — Deterministic Rules Engine 💤 LATER (+4 more)

### Community 13 - "MyLinks — Session Report"
Cohesion: 0.20
Nodes (9): Concept changes (new / practicing / owned), Decisions (mirrored to PROJECT.md), Done this session, Environment, MyLinks — Session Report, Never, Next step, Questions for manager (+1 more)

## Ambiguous Edges - Review These
- `Vault Hidden Profile` → `Sync-Ready Invariants`  [AMBIGUOUS]
  PROJECT.md · relation: conceptually_related_to
- `MyLinks` → `iOS App Target`  [AMBIGUOUS]
  README.md · relation: conceptually_related_to

## Knowledge Gaps
- **2 isolated node(s):** `Environment Setup Session`, `Gradle Run and Test Commands`
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 75 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **8 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `KMP + Compose Multiplatform Architecture` connect `M0 Scaffold & Shared Entry` to `Product Spec & Roadmap`, `Expect/Actual Platform Layer`, `Android Entry Point`?**
  _High betweenness centrality (0.139) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `App()` (e.g. with `AppAndroidPreview()` and `.onCreate()`) actually correct?**
  _`App()` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Environment Setup Session`, `Gradle Run and Test Commands` to the rest of the system?**
  _2 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `M0 Scaffold & Shared Entry` be split into smaller, more focused modules?**
  _Cohesion score 0.13970588235294118 - nodes in this community are weakly interconnected._
- **Why does `MyLinks` connect `Product Spec & Roadmap` to `M0 Scaffold & Shared Entry`?**
  _High betweenness centrality (0.128) - this node is a cross-community bridge._

### Low-confidence Hints
_AMBIGUOUS edges — the extractor was unsure. Verify before acting on these._

- **What is the exact relationship between `Vault Hidden Profile` and `Sync-Ready Invariants`?**
  _Edge tagged AMBIGUOUS (relation: conceptually_related_to) - confidence is low._
- **What is the exact relationship between `MyLinks` and `iOS App Target`?**
  _Edge tagged AMBIGUOUS (relation: conceptually_related_to) - confidence is low._