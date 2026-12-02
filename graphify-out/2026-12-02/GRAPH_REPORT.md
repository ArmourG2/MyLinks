# Graph Report - MyLinks  (2026-11-30)

## Corpus Check
- Corpus is ~4,181 words - fits in a single context window. You may not need a graph.

## Summary
- 127 nodes · 164 edges · 12 communities (5 shown, 7 thin omitted)
- Extraction: 90% EXTRACTED · 9% INFERRED · 1% AMBIGUOUS · INFERRED: 15 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- Product Spec & Roadmap
- M0 Scaffold & Shared Entry
- iOS SwiftUI Shell
- Cross-Platform Tests
- Expect/Actual Platform Layer
- Android Entry Point

## God Nodes (most connected - your core abstractions)
1. `MyLinks` - 22 edges
2. `App()` - 9 edges
3. `Platform` - 9 edges
4. `KMP + Compose Multiplatform Architecture` - 7 edges
5. `ComposeView` - 5 edges
6. `Greeting` - 5 edges
7. `Obsidian-Native ZIP Export` - 5 edges
8. `MainActivity` - 4 edges
9. `AppAndroidPreview()` - 4 edges
10. `ContentView` - 4 edges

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

## Communities (12 total, 7 thin omitted)

### Community 0 - "Product Spec & Roadmap"
Cohesion: 0.16
Nodes (15): Bookmark / Folder / Tag Data Model, Environment Setup Session, Obsidian-Native ZIP Export, Tiered Import Validation, M1 Organizing Core, M2 Metadata and Images, M3 Rules Engine, M4 Export, Import, Sharing (+7 more)

### Community 1 - "M0 Scaffold & Shared Entry"
Cohesion: 0.12
Nodes (10): main(), KMP + Compose Multiplatform Architecture, M0 Foundation, iOS App Target, KMP Wizard Scaffold, Gradle Run and Test Commands, App(), Greeting (+2 more)

### Community 2 - "iOS SwiftUI Shell"
Cohesion: 0.14
Nodes (8): ComposeView, ContentView, .body, iOSApp, .body, Shared, SwiftUI, UIKit

### Community 3 - "Cross-Platform Tests"
Cohesion: 0.15
Nodes (4): SharedLogicAndroidHostTest, SharedCommonTest, SharedLogicIOSTest, SharedLogicDesktopTest

### Community 5 - "Expect/Actual Platform Layer"
Cohesion: 0.22
Nodes (8): AndroidPlatform, getPlatform(), getPlatform(), Platform, getPlatform(), IOSPlatform, getPlatform(), JVMPlatform

## Ambiguous Edges - Review These
- `MyLinks` → `iOS App Target`  [AMBIGUOUS]
  README.md · relation: conceptually_related_to
- `Sync-Ready Invariants` → `Vault Hidden Profile`  [AMBIGUOUS]
  PROJECT.md · relation: conceptually_related_to

## Knowledge Gaps
- **4 isolated node(s):** `UIKit`, `Shared`, `Environment Setup Session`, `Gradle Run and Test Commands`
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 43 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **7 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `KMP + Compose Multiplatform Architecture` connect `M0 Scaffold & Shared Entry` to `Product Spec & Roadmap`, `Expect/Actual Platform Layer`, `Android Entry Point`?**
  _High betweenness centrality (0.227) - this node is a cross-community bridge._
- **Are the 6 inferred relationships involving `App()` (e.g. with `AppAndroidPreview()` and `.onCreate()`) actually correct?**
  _`App()` has 6 INFERRED edges - model-reasoned connections that need verification._
- **What connects `UIKit`, `Shared`, `Environment Setup Session` to the rest of the system?**
  _4 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `M0 Scaffold & Shared Entry` be split into smaller, more focused modules?**
  _Cohesion score 0.11578947368421053 - nodes in this community are weakly interconnected._
- **Why does `App()` connect `M0 Scaffold & Shared Entry` to `Compose UI Imports`, `Android Entry Point`?**
  _High betweenness centrality (0.197) - this node is a cross-community bridge._

### Low-confidence Hints
_AMBIGUOUS edges — the extractor was unsure. Verify before acting on these._

- **What is the exact relationship between `MyLinks` and `iOS App Target`?**
  _Edge tagged AMBIGUOUS (relation: conceptually_related_to) - confidence is low._
- **What is the exact relationship between `Sync-Ready Invariants` and `Vault Hidden Profile`?**
  _Edge tagged AMBIGUOUS (relation: conceptually_related_to) - confidence is low._