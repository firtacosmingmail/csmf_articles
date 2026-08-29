# csmf_articles

Companion code repo for [csmf.ro](https://csmf.ro), Cosmin's personal dev
blog. Every code-walkthrough article on the blog gets a real, runnable
Android app here, on its own branch — this is *not* a demo/snippet
graveyard, it's the actual working project a reader could clone and run.

## How this repo fits the bigger picture

- The blog itself (`csmf`, sibling repo under `~/Documents/projects/`) is
  a separate Next.js + Supabase monorepo. It never contains this repo's
  code directly — a post just links to a branch here.
- Article ideas are tracked as Linear sub-issues under **FLE-78**
  ("Articles to write for csmf.ro", FlexySpot workspace), filed by the
  `describe-csmf-article` skill.
- Writing and publishing an article — including everything in this repo —
  is driven by the `write-csmf-blog-post` skill (account-level, and also
  vendored into `csmf`'s `.claude/skills/`). Its
  `references/code-articles.md` is the authoritative step-by-step for the
  branch-per-article workflow; this file is the project-level orientation
  for anyone (or any Claude session) landing directly in this repo.

## Branch convention

- `main` holds a minimal shared skeleton, not a growing shared codebase —
  currently the stock Android Studio "Empty Activity" (Compose) template,
  package `ro.csmf.blog`, one `MainActivity` rendering "Hello Android".
  Treat `main` as the base new article branches fork from, not something
  to build features on directly.
- One branch per article: **`article/[article_slug]`**, using the *same
  slug as the corresponding blog post* so the two are trivially
  correlated (post slug `kotlin-flow-basics` → branch
  `article/kotlin-flow-basics`).
- Each article branch should be a complete, working app demonstrating
  exactly what that article teaches — minimal, but not a stub. Every code
  snippet quoted in the article's prose is copied verbatim from that
  branch; if a snippet needs trimming for readability, trim it in the
  branch's actual code (extract a focused function, say) rather than only
  in the article text, so the two can't drift apart.
- Commit as you go on an article branch rather than one giant commit —
  useful if a later article ends up wanting to reference an earlier
  commit's state.

## Stack (as of the `main` skeleton — check `gradle/libs.versions.toml`
for current values before trusting these, they'll move as articles use
newer APIs)

- Kotlin 2.2.10, Jetpack Compose (BOM `2026.02.01`), single-module `app`.
- AGP 9.3.2, Gradle wrapper 9.5.0.
- `compileSdk`/`targetSdk` 37, `minSdk` 24.
- `compileOptions` currently pins Java source/target compatibility to 11
  — bump this per-article if a feature being demonstrated needs newer
  language-level APIs; don't assume 11 is a hard ceiling for future work.
- `gradle/gradle-daemon-jvm.properties` requests **toolchain Java 25** via
  the `foojay-resolver-convention` plugin — Gradle auto-downloads a
  matching JDK the first time a task runs, *if* it can reach
  `api.foojay.io` (confirmed reachable from the bridged shell as of
  2026-08-29; re-check if a build fails at the toolchain-download step).

## Building and testing — what's actually possible from where

If you're a Claude session working through the device bridge to Cosmin's
Mac (`device_bash`, a separate **Linux** VM, not the Mac itself):

- `./gradlew assembleDebug`, `./gradlew test` (unit tests), and
  `./gradlew lint` are the real, reachable bar — they don't need a device
  or emulator, just network access for Gradle/Maven/toolchain downloads
  (confirmed working) and the Android SDK (`~/Library/Android/sdk` on the
  Mac — request folder access to it if a session doesn't already have it;
  currently has `platforms/android-37.0` and `build-tools/36.0.0`, no
  `cmdline-tools`, so ask Cosmin to add a platform in Android Studio if
  one is missing).
- **`adb` and the SDK's `emulator` binary are macOS executables and
  cannot run in that Linux shell at all.** No `adb devices`, no launching
  the app, no instrumented (`androidTest`) runs are possible from there —
  full stop, not a missing setup step. State plainly which bar was
  actually hit (compiled + unit-tested vs. also manually launched) rather
  than implying more verification happened than did, and ask Cosmin to do
  a final manual open-and-click-through in Android Studio on his own
  machine before calling an article's code done.
- **Git lock gotcha on this bridge:** a git write here can leave a stray,
  empty `.git/index.lock` (or `.git/objects/**/tmp_obj_*`) behind if file
  deletion hasn't been enabled for `~/Documents/projects` in the current
  session — the *next* git command then fails with "Another git process
  seems to be running." Request delete permission for
  `~/Documents/projects` once per session before doing git work here (in
  either this repo or `csmf`); after that, git cleans up its own locks
  normally.
- **No push credentials are configured in the bridged shell by default.**
  `git push` fails asking for a username until Cosmin has set credentials
  up there himself. Don't improvise around a missing-credential push
  failure — stop and say so. (Also: `main`'s upstream tracking has
  pointed at a now-gone `origin/main` before — if `git push` complains
  about that, `git push -u origin main` re-establishes it once
  credentials work.)

## Keeping this file current

Update this file when the skeleton's stack changes (a version bump that
matters, a move to multi-module, a new baseline dependency every article
branch should assume) — not for per-article specifics, those belong in
that article's own branch and its blog post.
