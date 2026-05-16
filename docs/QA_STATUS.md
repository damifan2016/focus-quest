# QA Status

## Current Automated Gate

Command:

```bash
scripts/qa_check.sh
```

Equivalent Gradle tasks:

```bash
JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home" ./gradlew :app:testDebugUnitTest :app:assembleDebug --quiet
```

Latest result:

- Unit tests: Passed
- Debug build: Passed
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`

## Current Device Gate

Command:

```bash
scripts/device_qa_check.sh
```

Equivalent Gradle tasks:

```bash
JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home" ./gradlew :app:testDebugUnitTest :app:assembleDebug :app:connectedDebugAndroidTest --quiet
```

Latest result on Xiaomi 6X:

- Device detected: `MI_6X`, product/device `wayne`, serial `fa81c44b`
- Android version: 9
- API level: 28
- Screen: 1080x2160, 440dpi
- Connected Compose UI tests: Passed
- Test report: `app/build/reports/androidTests/connected/debug/index.html`

## Current Coverage

Automated checks cover:

- Timer formatting.
- Negative timer formatting guard.
- Streak calculation.
- No-streak behavior when today has no session.
- Progress stats for today sessions, streak, XP, and level.
- Kotlin/Compose debug build compilation.
- Device UI: adding a task through the task input.
- Device UI: completing a QA session and verifying XP/streak progress.

Manual/device QA still needed:

- Task complete and delete through visible controls.
- Timer start, pause, resume, reset through visible controls.
- SharedPreferences persistence after app restart.
- Small-screen layout.

## Device State

Current environment:

- Android Studio is installed.
- Android SDK is installed.
- Xiaomi 6X is connected and authorized through ADB.
- No Android Virtual Device was configured.

Notes:

- MIUI blocked `adb shell pm clear`, so clean-state tests should prefer uninstall/reinstall or instrumentation-level state reset.
- Host-level `adb input tap/swipe` did not reliably inject gestures into the app on this phone. Compose instrumentation tests are the reliable device QA path.
