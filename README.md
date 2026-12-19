# WakeQuest — Wake Up. Stay Awake.
Offline, privacy-first Android alarm clock and sleep assistant (Kotlin, Compose, Material 3, Room, Hilt).
Independent implementation; no Alarmy code, assets or branding.

**Status: Phase 1 (Foundation) source present and hardened. NOT yet compiled or run** — see PROGRESS.md.

## Build (on a machine with JDK 17+, Android Studio / Android SDK)
1. Open the folder in Android Studio (Ladybug or newer). Generate the Gradle wrapper once with `gradle wrapper --gradle-version 8.9` (the wrapper is not committed yet).
2. Dependency versions in `gradle/libs.versions.toml` were chosen from author knowledge and are **unverified**; bump to current stable on first sync.
3. `./gradlew :app:assembleDebug` · `./gradlew :app:testDebugUnitTest` · `./gradlew :app:lintDebug`
4. Privacy gate: `./gradlew :app:verifyReleaseManifest` (fails on INTERNET or other forbidden permissions). It also runs as part of `./gradlew check`.
5. CI (`.github/workflows/build-apk.yml`) runs steps 3–4 and uploads the debug APK and reports on every pull request and on `main`.

## Release signing (user-controlled)
Generate a key you keep offline: `keytool -genkeypair -v -keystore wakequest-release.jks -alias wakequest -keyalg RSA -keysize 4096 -validity 10000`.
Create `keystore.properties` (git-ignored) with `storeFile, storePassword, keyAlias, keyPassword`. Never commit either file.
Without it the release build is unsigned (there is deliberately no debug-signing fallback).
