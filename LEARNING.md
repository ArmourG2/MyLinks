# LEARNING.md — Concept Ledger

> Tracks what RatUser knows **per concept** (not per language). Explanation depth
> follows the state in this table, not whether the topic is "Kotlin".
> States: `new` · `rusty` · `practicing` · `owned` (see AGENTS.md).
> `owned` = written correctly twice independently. Only then skip explanations.

| Concept | State | Last seen | Where used |
|---|---|---|---|
| KMP project structure (shared + platform app modules) | `new` | 2026-12-02 | `settings.gradle.kts`, `shared/build.gradle.kts`, `androidApp/` |
| Compose Multiplatform shared UI | `rusty` | 2026-12-02 | `shared/src/commonMain/.../App.kt` |
| `@Composable` functions | `rusty` | 2026-12-02 | `App.kt`, `MainActivity.kt` |
| Compose state (`remember`, `mutableStateOf`, `by`) | `rusty` | 2026-12-02 | `App.kt` |
| `expect` / `actual` mechanism | `new` | 2026-12-02 | `Platform.kt`, `Platform.android.kt`, `Platform.jvm.kt` |
| Gradle version catalogs (`libs.versions.toml`) | `practicing` | 2026-12-02 | `gradle/libs.versions.toml`, `shared/build.gradle.kts` |
| Gradle task names for this project | `new` | 2026-12-02 | `./gradlew :androidApp:assembleDebug`, `:shared:jvmTest` |
| Kotlin coroutines / `Flow` | `rusty` | — | Sprint 1 (repository observation) |
| SQLDelight (schema `.sq`, generated queries) | `new` | — | Sprint 1 (pending DB decision) |
| KMP database driver (`expect/actual` factory) | `new` | — | Sprint 1 |
| ViewModel + `StateFlow` in Compose Multiplatform | `new` | — | Sprint 2 |
| Compose navigation | `new` | — | Sprint 2 |
| Markdown front-matter parsing | `new` | — | Sprint 6 |

## Notes
- Kotlin itself: treat as `practicing` — language basics are known, but specifics
  (interfaces, classes, visibility, backing fields, packages) may need a refresher.
- Compose is `rusty`, not `owned`: the student used Jetpack Compose before, but
  not recently in this project.
- Update states at session end. `new` → `practicing` once demonstrated in project;
  `practicing` → `owned` only after two independent correct uses.
