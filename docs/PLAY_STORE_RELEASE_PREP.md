# Play Store Release Prep

## Current Release Target

- App: Focus Quest
- Package: `com.focusquest.app`
- Version name: `0.1.0`
- Version code: `1`
- Release type: Internal testing first
- Upload bundle: `release/focus-quest-0.1.0/focus-quest-0.1.0-signed.aab`

## Assets

- High-res icon: `assets/brand/play-store-icon-512.png`
- Logo source: `assets/brand/focus-quest-logo.svg`
- Adaptive launcher icon: `app/src/main/res/drawable/ic_launcher_foreground.xml`

## Store Listing

Use:

- `docs/PLAY_STORE_DRAFT.md`
- `docs/RELEASE_SIGNING.md`
- App name candidate: `Focus Quest: Task Timer`
- Short description: `Turn tasks into quests with a 25-minute focus timer, XP, streaks, and simple progress tracking.`

## Privacy and Data Safety

Use:

- `docs/PRIVACY_POLICY.md`

Suggested Google Play data safety answers for the current MVP:

- Data collected: No
- Data shared: No
- Data encrypted in transit: Not applicable because no data is transmitted
- Account creation: No
- Users can request data deletion: Not applicable for server data; local data can be removed by uninstalling or clearing app storage
- Ads: No
- In-app purchases: No

## Build Commands

Debug smoke gate:

```bash
scripts/qa_check.sh
```

Unsigned release bundle smoke check:

```bash
JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home" ./gradlew :app:bundleRelease
```

Output:

```text
app/build/outputs/bundle/release/app-release.aab
```

Prepared upload package:

```text
release/focus-quest-0.1.0/
```

Contains:

- `focus-quest-0.1.0-signed.aab`
- `play-store-icon-512.png`
- `PLAY_STORE_DRAFT.md`
- `PRIVACY_POLICY.md`
- `PLAY_STORE_RELEASE_PREP.md`

## Before Production Release

- Create a proper upload keystore and configure release signing.
- Upload to Internal testing first.
- Add 2-5 screenshots.
- Add privacy policy URL.
- Complete data safety form.
- Test install through Play internal testing.
- Only then promote to production.
