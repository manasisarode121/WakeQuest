# Progress
## Phase 1 — Foundation: SOURCE PRESENT AND HARDENED, NOT YET COMPILED
Source: Gradle KTS + version catalog, manifest (no permissions), Hilt app/DI, Room schema v1 (6 of 23 spec entities), DAOs,
repositories + mappers, DataStore appearance settings, Keystore AES-GCM helper, Material 3 theme (light/dark/AMOLED/accent/high contrast),
5-tab navigation, working Settings (appearance) screen, en/hi/mr strings, adaptive launcher icon, manifest privacy-gate Gradle task, 4 JVM unit tests.

### Recovery note
The Kotlin sources were not in the branch history. They were recovered from an unreferenced git tree (`67f0b40`, from a botched
merge commit `0a451f2`). That tree contained unresolved merge conflicts in 7 files; they were resolved by keeping the local side,
which matches that merge's stated intent ("keeping local app config files"). Verify that this matches your own copy before committing.

### Hardening applied (this change)
- Build: `lint` checks release builds and writes XML/HTML reports; unit tests return default Android values; `verifyReleaseManifest`
  runs as part of `check`; Gradle parallel execution and build cache enabled.
- Code: `KeystoreCipher` reads its nonce and ciphertext with explicit buffer calls (no overloaded method reference).
- Release: R8 keeps line numbers and hides the source-file name for readable but non-revealing crash reports.
- CI: runs on pull requests and `main`; least-privilege token; timeouts; unit tests, lint and privacy gate before the APK build; reports uploaded.
- Dependabot for Gradle and GitHub Actions. Duplicate pre-API-26 launcher vector removed (minSdk is 26).
- `.gitignore`: added Kotlin, native, capture, APK/AAB and heap-dump outputs.

### Not done / not verified
- **Nothing has been compiled or run.** The authoring environment had no JDK, Gradle or Android SDK.
- Gradle wrapper (`gradlew`, `gradle-wrapper.jar`) is not committed. Run `gradle wrapper --gradle-version 8.9` once.
- Library versions (AGP 8.7.3, Kotlin 2.0.21, Compose BOM 2024.10.01, etc.) are unverified and likely out of date.
- KeystoreCipher has no tests (requires instrumented test on a device or emulator).
- 17 spec entities, migration tests, reduced-motion handling, TalkBack audit, dependency verification, onboarding: not started.
- Sleep/Morning/Reports tabs are labelled "Not available yet" scaffolds with no fake data. Alarm tab shows only a stored-alarm count; no add button until Phase 2.
- Physical-device validation of alarm reliability is mandatory and not started.
