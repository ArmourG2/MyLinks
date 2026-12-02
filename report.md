# MyLinks — Session Report

**Date / Stage:** 2026-12-02 · Sprint 1 start (setup sync + scope correction)

## Done this session
- Read PROJECT.md, AGENTS.md, SPRINTS.md; verified actual state with Graphify.
- Removed iOS completely: deleted `iosApp/`, `shared/src/iosMain`, `shared/src/iosTest`; removed the `iosArm64`/`iosSimulatorArm64` targets from `shared/build.gradle.kts`. Backup at `/tmp/opencode/mylinks-ios-backup-2026-12-02`.
- Rewrote `README.md` for the real layout (Android active, desktop parked, no iOS).
- Repaired invalid filesystem timestamps (negative mtime, year 1881) on 10 scaffold directories that broke Compose resource processing.
- Verified builds:
  - `./gradlew :androidApp:assembleDebug` → BUILD SUCCESSFUL; APK at `androidApp/build/outputs/apk/debug/androidApp-debug.apk` (≈15 MB).
  - `./gradlew :desktopApp:classes` → BUILD SUCCESSFUL (desktop still compiles while parked).
- Docs synced:
  - `AGENTS.md` — Android-only scope, iOS dropped, real module layout, SPRINTS sync rule, Graphify usage, git-not-initialized note.
  - `SPRINTS.md` — full rewrite to mirror reality; iOS removed; desktop tasks parked; `composeApp` references removed; git task re-opened; feature boxes for verified scaffold/iOS removal set to done.
  - `PROJECT.md` — scope/stack/module layout/backlog/open questions/next session updated; 2026-12-02 decision entry added.
  - `LEARNING.md` — created (concept ledger).
- Graphify: `graphify update .` → 145 nodes / 174 edges / 15 communities. Code graph no longer contains iOS sources. Doc-section nodes are stale (semantic tier does not refresh on AST update); one `README.md → iOS App Target` node still lingers.

## Concept changes (new / practicing / owned)
- `KMP project structure` → `new` (explained via the real module layout).
- `expect/actual mechanism` → `new` (Platform seam), deeper work next session.
- `Gradle version catalogs` → `practicing`.
- `Compose state` / `@Composable` → `rusty`.
- `SQLDelight`, `KMP DB driver`, `ViewModel + StateFlow` → `new` (pending DB choice).

## Struggles & unlocks used
- Build failed with `Invalid Timestamp -2785708036854` on `composeResources/drawable`. Root cause: directory mtimes before 1970 (1881) from the scaffold copy. Fixed by resetting mtime to now; build then passed. No unlock phrase used.
- Doc/reality conflicts found and resolved by student decisions (see below).

## Decisions (mirrored to PROJECT.md)
- **iOS dropped** (not parked): cost/locked ecosystem, sideloading friction, low expected usage. Future revisit only on explicit request.
- **Android is the only active target**; desktop stays buildable but parked.
- **Module layout confirmed:** `shared` + `androidApp` + `desktopApp` (KMP Wizard); no `composeApp`.
- **SPRINTS.md** is synced only at session end or by explicit green light; AI may correct factual status, not tick feature completion.
- **DB chosen: SQLDelight 2.x (provisional).** Student selected it; rationale is
  SQL-first + mature KMP + no KSP. Correction recorded: Room 3.x is also KMP, so
  "Room is not multiplatform" is no longer a valid reason. Revisit if manual
  mapping / @Relation / Paging friction appears.

## Next step
1. Student runs `git init` + first commit.
2. Wire SQLDelight deps (version catalog), Android driver, schema
   (Bookmark/Folder/Tag/BookmarkTag), queries, repository, CRUD test.

## Questions for manager
- Approve the Android-only rewrite of Sprints 2/3/7 and the desktop parking list?
- Is SQLDelight acceptable as the provisional choice, with Room 3 as the documented fallback?
- Should the graph get a full semantic rebuild now (to refresh doc nodes), or wait until after the DB schema lands?
