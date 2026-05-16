# Focus Quest

Focus Quest is a lightweight Android focus timer that turns daily tasks into short quests.

The app helps users create a task, start a focus session, complete the session, and build momentum through XP, streaks, levels, and simple progress feedback.

## MVP

- Task list for current focus goals.
- Focus timer with start, pause, reset, and completion recording.
- Timer presets for common work/break rhythms.
- Local progress tracking for sessions, streak, XP, and level.
- Simple gamified feedback without accounts, ads, or cloud sync.

## Tech Stack

- Native Android
- Kotlin
- Jetpack Compose
- Gradle
- Local-only app state

## Project Structure

- `app/` - Focus Quest Android app source.
- `docs/` - product brief, backlog, QA notes, Play Store draft, release checklist, and privacy policy.
- `assets/brand/` - app branding and Play Store icon assets.
- `scripts/` - local QA helper scripts.
- `release/focus-quest-0.1.0/` - release notes and store-copy artifacts. Signed binaries are ignored.

## Development

Run the local QA script:

```bash
scripts/qa_check.sh
```

Build a debug APK:

```bash
./gradlew :app:assembleDebug
```

Install a debug APK on a connected Android device:

```bash
./gradlew :app:installDebug
```

Build a release bundle:

```bash
./gradlew :app:bundleRelease
```

Release signing is configured through environment variables:

- `FOCUS_QUEST_STORE_FILE`
- `FOCUS_QUEST_STORE_PASSWORD`
- `FOCUS_QUEST_KEY_ALIAS`
- `FOCUS_QUEST_KEY_PASSWORD`

Keystores, signed APK/AAB files, local device screenshots, and build caches are intentionally ignored by Git.

## Release Docs

- [Product brief](./docs/FOCUS_QUEST_BRIEF.md)
- [Backlog](./docs/BACKLOG_FOCUS_QUEST.md)
- [QA status](./docs/QA_STATUS.md)
- [Play Store draft](./docs/PLAY_STORE_DRAFT.md)
- [Play Store release prep](./docs/PLAY_STORE_RELEASE_PREP.md)
- [Privacy policy](./docs/PRIVACY_POLICY.md)
- [Release signing](./docs/RELEASE_SIGNING.md)
- [Release checklist](./docs/RELEASE_CHECKLIST.md)
