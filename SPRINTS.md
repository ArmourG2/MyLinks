# SPRINTS.md — MyLinks Progress Tracker

> Companion to PROJECT.md. PROJECT.md = decisions & backlog. This file = execution progress.
> Relaxed Agile: no deadlines, no estimates. One sprint ACTIVE at a time. Split a sprint if it grows too big.
> Last synced: 2026-12-02 (green-light sync — see `report.md`)

## Conventions
- `[ ]` todo → `[x]` done. **RatUser ticks feature boxes**, after the sprint's "Done when" passes.
- AI (OpenCode + Graphify) = guiding teacher, not independent dev. It reads structure, leaves hints, never implements features solo.
  - Hints here: blockquotes starting with `> 🧭 AI:` under the relevant task or sprint.
  - Hints in code: `// NOTE:` comments pointing at what to do next.
- New decisions (library choices, format changes) → log in PROJECT.md first, reference here.
- When a sprint finishes: flip its header to ✅ DONE, mark the next one 🔨 ACTIVE.
- Status: ✅ DONE · 🔨 ACTIVE · ⏭️ NEXT · 💤 LATER
- During a green-lighted sync (session end or explicit approval), the AI may correct factual status — e.g. a box that was ticked for an artifact that does not exist — and update scope wording. Feature completion stays RatUser's call.

## Scope lock (2026-12-02)
- **Android is the only active target.**
- **iOS is dropped** (not parked): no `iosApp/`, no `iosMain`/`iosTest`, no iOS Gradle targets. See PROJECT.md for reasons.
- **Desktop is parked**, not dropped: the module must keep building, but no feature work until PROJECT.md unlocks it.
- Scaffold was generated with the **Kotlin Multiplatform Wizard**: modules are `shared` + `androidApp` + `desktopApp`. There is no `composeApp` module.

---

## SPRINT 0 — Setup & Ground Rules ✅ DONE
- [x] Stack locked: KMP + Compose Multiplatform; Android active (Desktop parked, iOS dropped)
- [x] `.gitignore` created
- [x] PROJECT.md created (decisions + backlog)
- [x] Build tool decision: **Gradle** (version catalogs), not Amper
- [x] Wayland question resolved: desktop runs via XWayland, no special work needed
- [x] SPRINTS.md created
- [x] AGENTS.md created (mentor behavior spec)
> Correction 2026-12-02: the old `Git repo + .gitignore` box was ticked, but no `.git`
> existed. That task is re-opened as the first item of Sprint 1.

## SPRINT 1 — Skeleton & Data Foundation 🔨 ACTIVE
**Goal:** Android build verified; Bookmark schema + repository exist with tests. NO UI work.
**Scope:** Android only. Desktop stays launchable but gets no DB work until PROJECT.md unlocks it.
- [x] Scaffold generated with the Kotlin Multiplatform Wizard: `shared` + `androidApp` + `desktopApp` (no `composeApp`); Android build verified 2026-12-02
- [x] Remove iOS completely: no `iosApp/`, no `iosMain`/`iosTest`, no iOS targets in `shared/build.gradle.kts`
- [ ] Get version control running: `git init` + first commit (student runs; not an AI command)
- [ ] Verify Android build: `./gradlew :androidApp:assembleDebug`, install and launch on device/emulator
- [ ] Confirm DB choice in PROJECT.md (options + tradeoffs, then WAIT for student; current suggestion: SQLDelight)
- [ ] Wire DB plugin + dependencies through `gradle/libs.versions.toml`
- [ ] DB driver: Android implementation; keep `commonMain` driver-free until desktop is unlocked (add a JVM actual only if a shared test needs it)
- [ ] Schema: Bookmark, Folder (nested via `parent_id`), Tag + BookmarkTag join table — UUID/text keys, `createdAt`/`updatedAt`/`deletedAt`
- [ ] Core queries: insert / update / soft-delete / observe-all / get-by-id
- [ ] BookmarkRepository in `commonMain` exposing queries as `Flow`
- [ ] commonTest (or Android host test if the driver is Android-only): CRUD round-trip on an in-memory driver

**Done when:** `:androidApp:assembleDebug` passes, DB tests are green, the app launches on Android, and no iOS artifacts remain.
> 🧭 AI: DB choice is the gate — present 2–3 options and wait. Do not add SQLDelight just because it is the default.

## SPRINT 2 — Minimal Shared UI ⏭️ NEXT
**Goal:** manually add / view / edit / delete bookmarks on Android.
- [ ] State holder (ViewModel + StateFlow) in `commonMain`; DI decision logged (manual vs Koin)
- [ ] Bookmark list screen (LazyColumn: title, URL, preview placeholder)
- [ ] Add/Edit screen: URL, title, per-entry notes
- [ ] Delete with confirm or undo
- [ ] Simple navigation: list ↔ detail/edit

**Done when:** full manual CRUD works on Android from shared composables. Desktop UI parity stays parked.

## SPRINT 3 — Metadata & Preview Images 💤 LATER
**Goal:** links capture title/favicon; custom previews on Android.
- [ ] Ktor client in `commonMain` + Android engine (desktop engine only when unlocked)
- [ ] Fetch page title (+ favicon) on save; timeout + offline-friendly failure (keep manual title)
- [ ] `expect/actual` image storage (app-data/previews), path saved on Bookmark — Android first
- [ ] Android: photo/gallery picker + clipboard image
- [ ] Render previews in list + detail

**Done when:** saved links auto-get titles; custom preview images work on Android. Desktop paste/picker is parked.

## SPRINT 4 — Deterministic Rules Engine 💤 LATER
**Goal:** auto-tagging, folder routing, title rewriting. Engine first, UI second.
- [ ] Rule model: ordered rules; conditions (domain / URL pattern / title keyword) → actions (tags, folder, title rewrite)
- [ ] Pure-Kotlin engine in `commonMain` + unit tests FIRST
- [ ] Persist rules; apply on bookmark save
- [ ] Dry-run preview: show what would change before applying
- [ ] Rules editor UI (create / reorder / toggle)
- [ ] "Re-run rules on all bookmarks" action

**Done when:** same input always yields same output; tests cover ordering and conflicts.

## SPRINT 5 — Organization & Search 💤 LATER
- [ ] Folder tree UI (nested) + move bookmarks
- [ ] Tag filtering (chips), combined folder/tag views
- [ ] Full-text search (SQLite FTS5) over title / URL / notes
- [ ] Sort options (created / updated / title)
- [ ] Multi-select bulk actions: move / tag / delete

**Done when:** a 500+ bookmark test set stays fast to browse and search on Android.

## SPRINT 6 — Markdown Zip Export / Import 💤 LATER
**Goal:** Obsidian-style zip, app's own format ONLY.
- [ ] Write format spec into PROJECT.md (front-matter fields, folder layout, assets)
- [ ] Exporter: zip of .md files + preview assets
- [ ] Importer: validation, mapping back to entities, dedupe/conflict strategy
- [ ] Round-trip test: export → wipe → import → identical data

**Done when:** round-trip test green; zip readable as plain Markdown in Obsidian.

## SPRINT 7 — Ship v1 (Android) 💤 LATER
- [ ] Android signed release APK (AAB only if Play Store is ever chosen)
- [ ] App icon, empty/error states
- [ ] Manual QA pass on Android
- [ ] Tag v1.0.0

**Done when:** an installable Android artifact exists and daily-use basics feel solid.

---

## 💤 Parking Lot (post-v1 — not sprints yet)
- **iOS variation** — dropped 2026-12-02. Revisit only if explicitly requested; Apple's paid/locked ecosystem + awkward sideloading + low expected usage.
- **Desktop feature parity** — DB driver, clipboard/file picker for images, packaging (MSI/EXE, .deb/.rpm/uber-jar), window-state persistence, UI scaling pass, native Wayland revisit.
- Self-hosted Docker sync server + sync protocol design
- Web extension (save into MyLinks from browser)
- Hidden Vault profile (password-gated)
