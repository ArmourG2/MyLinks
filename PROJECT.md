# MyLinks — PROJECT.md

> Offline-first bookmark manager — **Android first** · Desktop parked · iOS dropped.
> Status: Sprint 1 active (skeleton & data foundation)
> Last updated: 2026-12-02

---

## 1. Agent Instructions

**Role: guide and teacher — not ghostwriter.**

- The user writes the code. The agent explains concepts, leaves hints and notes,
  reviews code, and unblocks. Never dump a finished feature without walkthrough.
- User background: prior Android development (final-year project), comfortable
  with Gradle and version catalogs (`libs.versions.toml`), Jetpack Compose.
  New to: KMP/CMP project structure, multiplatform libraries, expect/actual.
- Develops on Linux (CachyOS, KDE Plasma) with the latest stable Android Studio.
  Uses Graphify for code-structure context — read this file first every session.
- Workflow: relaxed Agile, no deadlines. Small vertical slices.
  Definition of Done = works on **Android**; Desktop only when unlocked here.
- Guardrails:
  - No Android-only libraries in `commonMain`. Vet every dependency first.
  - Local DB is the single source of truth. Markdown is an interchange format only.
  - Sync-ready invariants (see §4.2) must never be broken.
  - The rules engine is deterministic pattern matching. No AI/ML, no network calls.
  - Prefer simple and predictable over clever.

## 2. Project Overview

### Problem
- Browser workspaces (Vivaldi) crash → saved tabs lost.
- Sharing links to self via WhatsApp is a hassle: no native Linux client,
  links drown among messages/images, effectively unsearchable.
- Existing tools fall short: Raindrop.io (online, not free/offline),
  Linkwarden (extension issues), Karakeep (usable, not great).
- "Auto-tagging" gated behind AI features elsewhere is just pattern matching.

### Goals
- Clean, offline, free link storage with folders, tags, and preview images.
- Deterministic user-defined rules: auto-tag, auto-folder, title cleanup.
- Custom preview images (paste / gallery / file) — not just auto-snapshots.
- Human-readable Markdown export/import (Obsidian-compatible).
- One shared Kotlin codebase: Android now; Windows/Linux desktop later (parked).
- iOS is out of scope (dropped 2026-12-02; see Discussion Log).

### Non-goals (v1)
- No accounts, no cloud dependency, no AI features.
- No in-app browser or WebView element picker (removed by decision).
- No import of arbitrary foreign Markdown — MyLinks format only.

### Tech stack (current)
- Kotlin Multiplatform + Compose Multiplatform (Material 3), Gradle + version
  catalogs. Scaffold generated with the Kotlin Multiplatform Wizard.
- **DB: SQLDelight 2.x** (chosen 2026-12-02, provisional — see §3 and §6).
  Ktor client, kotlinx.serialization, kotlinx-datetime, Coil 3, Koin or plain
  constructor injection.
- Targets: **Android** (min SDK 24, compile/target SDK 37) · Desktop JVM
  (parked, must keep compiling) · no iOS.

## 3. Discussion Log

### 2026-11-29 — Brainstorm session (decisions locked)
- **Name:** MyLinks.
- **Architecture:** KMP + CMP shared core; thin platform layers. Mobile + Desktop
  first, to avoid mobile-only dependency lock-in.
- **Storage:** local DB = truth; Markdown = export/import only.
- **Export layout:** one file per link, folders as directories (Obsidian-native).
  Single combined `.md` for small selections. Rejected: one-file-per-folder
  (hundreds of links = endless scrolling).
- **Export design:** pretty Markdown (headers, bold, `---`) for humans.
  Import ignores design; collects data only (frontmatter + Notes).
- **Notes:** per-entry user notes; stored in DB, exported under `## Notes`.
- **Images:** auto-fetch og:image + downscale (~512px WebP). Custom via
  gallery (Android), file picker (desktop), clipboard paste (both).
  WebView element pickers REMOVED (complexity + device-fragmentation bugs).
  Element picker will live in the web extension instead (parked).
- **Rules:** ordered top-to-bottom; tags accumulate from all matches;
  folder & title = first-match-wins. Unrouted links → "Inbox" + default tag
  (name chosen at first run, changeable in settings, always persists).
- **Import:** MyLinks format only. Minor edits (title/URL/notes) merge fine.
  Unknown tags → created as new tags. Wrong format → reject with per-file report.
  Missing image → import without preview + warning (default; adjustable).
- **Vault:** post-v1 hidden profile (see §4.7). Captured now, built later.
- **Parked:** web extension, Docker sync server, Windows installer, Vault.

### 2026-12-02 — Scope sync (decisions locked)
- **iOS dropped** entirely. Reasons: Apple's paid/locked ecosystem, awkward
  sideloading on standard devices, low expected usage. Removed `iosApp/`,
  `iosMain`/`iosTest`, and all iOS Gradle targets. A future iOS variation is
  allowed only on explicit request — never created by the agent on its own.
- **Android is the only active target.** Desktop stays in the build
  (`desktopApp` + `jvm` target) but is parked: no feature work until unlocked.
- **Scaffold source:** generated with the Kotlin Multiplatform Wizard.
  Real modules: `shared` + `androidApp` + `desktopApp`; there is no `composeApp`.
- **Progress sources:** Graphify graph + `SPRINTS.md` are the truth for what
  exists. `AGENTS.md` and `SPRINTS.md` were written after the scaffold and were
  corrected on this date.
- **Version control:** `.gitignore` exists; repo not initialized yet.
- **DB chosen: SQLDelight 2.x** (provisional). Reasons: SQL-first fits the
  "local DB is the source of truth" rule, exact SQL is reviewable, mature
  Kotlin Multiplatform support, no KSP in the build, and raw FTS5/CTEs stay
  available. Not chosen because "Room is not KMP" — Room 3.x is KMP too; that
  claim is outdated. Revisit trigger: if manual row mapping or missing
  `@Relation`/Paging/auto-migrations becomes real friction, re-evaluate Room 3.

## 4. Architecture Notes

### 4.1 Module layout (current: KMP Wizard multi-module)
```
MyLinks/
├── shared/
│   ├── commonMain/   ← ~90%: Compose UI, ViewModels, DB, rules engine
│   ├── androidMain/  ← Android seams (image codec, share intent later)
│   └── jvmMain/      ← Desktop seams (parked)
├── androidApp/       ← MainActivity, manifest, share-intent receiver
├── desktopApp/       ← main(), window, packaging (parked)
├── gradle/libs.versions.toml
└── PROJECT.md
```
No `composeApp` module and no iOS module/targets.

### 4.2 Sync-ready invariants (never break these)
- UUID primary keys (no auto-increment IDs).
- `createdAt` / `updatedAt` on every entity.
- Soft deletes (`deletedAt` tombstones).
- Offline-first: sync is a future background module, not a rewrite.

### 4.3 Data model sketch
- **Bookmark:** uuid, url, title, description, notes, previewPath, folderId,
  createdAt, updatedAt, deletedAt.
- **Folder:** uuid, name, ... (plus automatic "Inbox").
- **Tag:** uuid, name, color, icon, ... (plus persistent default tag).
- **BookmarkTag:** cross-reference (many-to-many).
- **Rule:** uuid, order, matcher, actions, enabled, ...

### 4.4 Export format spec (v1)
Full backup = zip, Obsidian-native layout:
```
MyLinks-2026-11-29.zip
├── Inbox/
│   └── some-article.md
├── GitHub Repos/
│   └── cool-repo.md
└── images/
    └── <uuid>.webp
```
Per-link file (design for humans; importer reads frontmatter + Notes only):
```
---
format: mylinks/1
uuid: 3f2a…
url: https://example.com/article
title: Some Article
tags: [reading, tech]
folder: Inbox
created: 2026-11-29T10:00:00Z
updated: 2026-11-29T10:00:00Z
preview: images/3f2a….webp
---
# Some Article

**URL:** <https://example.com/article>

![preview](images/3f2a….webp)

> Description fetched from the page.

---

## Notes
(user's own notes here)
```
Other export/share modes:
- Small selection → single combined `.md` (entries separated by `---`).
- Links-only → plain text, one URL per line.

### 4.5 Import validation (tiered)
| Case | Behavior |
|---|---|
| Valid MyLinks file | Import; UUID match = update, else create |
| Minor edits (title, url, notes) | Accept and merge |
| Unknown tags | Create as new tags |
| Missing image file | Import without preview + warning (default) |
| Broken frontmatter / wrong format | Reject file; per-file error report |
| Foreign Markdown | Not supported (non-goal) |

### 4.6 Rules engine
- Pure Kotlin in `commonMain`, fully unit-testable.
- Matchers: domain match, URL contains (regex later).
- Actions: add tags, route to folder, rewrite title (regex replace).
- Evaluation: top-to-bottom; tags accumulate; folder/title first-match-wins.
- Scope: global or per-URL. Applied on every save path (manual, share, extension).

### 4.7 Vault (post-v1 — after app is usable)
- Hidden section acting as a separate profile: own rules, folders, tags.
- Password gate (PIN / pattern / password). Session unlock:
  - Android: until app is killed from recents.
  - Desktop: until app is closed.
- Excluded from normal export by default.
- Optional separate export: enter vault password → set encryption password
  (or skip) → separate zip (encrypted or plain).
- Import of a vault export always lands in the vault.
- Open design points: at-rest encryption, password recovery policy,
  vault behavior under sync. Crypto = 🔴, do not underestimate.

## 5. Backlog

Status: `[ ]` todo · `[~]` doing · `[x]` done
Difficulty: 🟢 easy · 🟡 medium · 🔴 hard

### M0 — Foundation
| Status | Feature | Diff | Notes |
|---|---|---|---|
| [~] | KMP + CMP scaffold runs on Android (desktop parked) | 🟡 | Wizard-generated; `assembleDebug` passes; device launch check pending |
| [ ] | DB schema + SQLDelight (UUIDs, timestamps, tombstones) | 🟢 | SQLDelight 2.x chosen; wire deps next |
| [ ] | Walking skeleton: add URL + title → save → list | 🟡 | First Compose ↔ ViewModel ↔ DB wiring |

### M1 — Organizing core
| Status | Feature | Diff | Notes |
|---|---|---|---|
| [ ] | Folders CRUD, assign/move links | 🟢 | |
| [ ] | Tags CRUD, unlimited per link | 🟢 | |
| [ ] | Tag colors / icons | 🟢/🟡 | Curated icon set + picker grid |
| [ ] | Edit / soft-delete entries + per-entry Notes | 🟢 | |
| [ ] | Search + filter by tag/folder | 🟡 | SQL LIKE first; FTS later |
| [ ] | First-run setup (default tag) + settings | 🟢 | |
| [ ] | Receive Android share intent | 🟡 | androidMain seam; core pain point |

### M2 — Metadata & images
| Status | Feature | Diff | Notes |
|---|---|---|---|
| [ ] | Fetch title / description / og:image | 🟡 | Ktor + ksoup; handle errors/redirects |
| [ ] | Downscale pipeline (~512px WebP) | 🟡 | expect/actual: Bitmap vs Skiko — discuss during dev |
| [ ] | Custom image: gallery (Android) / file (desktop) | 🟢 | |
| [ ] | Paste image from clipboard (desktop) | 🟢 | |
| [ ] | Paste image from clipboard (Android) | 🟡 | Optional enhancement; Gboard/Samsung support it |

### M3 — Rules engine
| Status | Feature | Diff | Notes |
|---|---|---|---|
| [ ] | Matcher core + actions, unit-tested | 🟢 | Pure Kotlin; the anti-"AI" feature |
| [ ] | Title rewrite (regex replace) | 🟡 | Careful UX for regex power |
| [ ] | Rules UI: order, scope, test-against-URL | 🟡 | Mostly UI work |

### M4 — Export, import, sharing
| Status | Feature | Diff | Notes |
|---|---|---|---|
| [ ] | Export zip: per-link MD + images/ | 🟡 | Spec §4.4 |
| [ ] | Single-file MD export (small selections) | 🟢 | |
| [ ] | Links-only share (one URL per line) | 🟢 | |
| [ ] | Multi-select + share sheet / save-as | 🟢/🟡 | |
| [ ] | Import own format: UUID upsert + validation report | 🟡 | Tiered rules §4.5 |

### Parked — later aspects (nothing above blocks these)
| Status | Feature | Diff | Notes |
|---|---|---|---|
| [ ] | Web extension: snap URL/title/preview, rules, tags/folders | 🟡 | Aspect 3 |
| [ ] | Extension: element picker (uBlock-style) + paste button | 🔴 | Right home for the picker |
| [ ] | Docker sync server (mobile ↔ desktop) | 🟡🔴 | Aspect 4; LWW + tombstones, no CRDTs |
| [ ] | Windows installer (.msi) | 🟡 | Needs Windows machine or CI; Linux builds .deb/.rpm |

### Post-v1
| Status | Feature | Diff | Notes |
|---|---|---|---|
| [ ] | Vault: hidden profile + password gate + session unlock | 🟡🔴 | Spec §4.7 |
| [ ] | Vault: separate export, optional zip encryption | 🔴 | Real crypto — careful design |

### Removed from scope (do not resurrect without discussion)
- **iOS app/target** — dropped 2026-12-02 (Apple cost/lockdown, sideloading
  friction, low expected usage). A future variation needs an explicit request.
- In-app WebView element picker (Android) — device-fragmentation risk.
- In-app browser (desktop) — paste + extension cover it.
- Import of arbitrary/foreign Markdown — export is for use elsewhere (Obsidian).

## 6. Open Questions
- [x] SQLDelight vs Room KMP — **SQLDelight 2.x** chosen 2026-12-02 (provisional; revisit criteria in §3).
- [x] Single-module vs split-module — resolved: Wizard multi-module (`shared` + app modules).
- [ ] DB driver strategy for desktop when unlocked (JVM actual vs separate data layer).
- [ ] Image pipeline details (Bitmap on Android; Skiko only if desktop unlocks) — Sprint 3.
- [ ] Vault: at-rest encryption? recovery policy? sync behavior? — post-v1.
- [ ] App icon / theme — Sprint 7. (min SDK 24 already set by the Wizard.)
- [ ] Distribution (F-Droid, GitHub Releases, etc.) — much later.

## 7. Next Session
Sprint 1: Android build already verified (`:androidApp:assembleDebug`),
DB chosen (SQLDelight 2.x, provisional). Next: student runs `git init` + first
commit, then we wire SQLDelight deps, the Android driver, schema, repository,
and the CRUD round-trip test.