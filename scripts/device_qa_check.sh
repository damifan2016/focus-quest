#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
ANDROID_STUDIO_JBR="/Applications/Android Studio.app/Contents/jbr/Contents/Home"

if [[ -d "$ANDROID_STUDIO_JBR" ]]; then
  export JAVA_HOME="$ANDROID_STUDIO_JBR"
fi

cd "$ROOT_DIR"
./gradlew :app:testDebugUnitTest :app:assembleDebug --quiet

DEVICE_TEST_CLASS="com.focusquest.app.FocusQuestDeviceTest"
DEVICE_TESTS=(
  "addTaskShowsInTaskList"
  "completeTaskRemovesItFromActiveList"
  "deleteTaskRemovesItFromActiveList"
  "timerStartAndResetControlsWork"
  "debugCompleteSessionUpdatesProgress"
  "persistedTaskSurvivesActivityRecreate"
  "persistedSessionSurvivesActivityRecreate"
)

for test_name in "${DEVICE_TESTS[@]}"; do
  echo "Running device test: ${test_name}"
  ./gradlew :app:connectedDebugAndroidTest --quiet \
    -Pandroid.testInstrumentationRunnerArguments.class="${DEVICE_TEST_CLASS}#${test_name}"
done
