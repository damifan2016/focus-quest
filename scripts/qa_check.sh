#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
ANDROID_STUDIO_JBR="/Applications/Android Studio.app/Contents/jbr/Contents/Home"

if [[ -d "$ANDROID_STUDIO_JBR" ]]; then
  export JAVA_HOME="$ANDROID_STUDIO_JBR"
fi

cd "$ROOT_DIR"
./gradlew :app:testDebugUnitTest :app:assembleDebug --quiet
