# Release Signing

Google Play requires a signed Android App Bundle.

This repo does not store keystores or passwords.

## Create an Upload Keystore

Run this outside git-tracked files:

```bash
mkdir -p ~/.android-upload-keys
"/Applications/Android Studio.app/Contents/jbr/Contents/Home/bin/keytool" \
  -genkeypair \
  -v \
  -keystore ~/.android-upload-keys/focus-quest-upload.jks \
  -alias focus_quest_upload \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000
```

Keep the password somewhere safe.

## Build a Signed Bundle

```bash
export FOCUS_QUEST_STORE_FILE="$HOME/.android-upload-keys/focus-quest-upload.jks"
export FOCUS_QUEST_STORE_PASSWORD="<store-password>"
export FOCUS_QUEST_KEY_ALIAS="focus_quest_upload"
export FOCUS_QUEST_KEY_PASSWORD="<key-password>"

JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home" ./gradlew :app:bundleRelease
```

Output:

```text
app/build/outputs/bundle/release/app-release.aab
```

## Verify Signing

```bash
"/Applications/Android Studio.app/Contents/jbr/Contents/Home/bin/jarsigner" \
  -verify \
  -verbose \
  -certs \
  app/build/outputs/bundle/release/app-release.aab
```

If no signing environment variables are set, Gradle still builds an unsigned bundle for local release checks.
