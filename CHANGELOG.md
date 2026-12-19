# Changelog
## Unreleased
- Recovered Phase 1 Kotlin sources from an unreferenced git tree; resolved merge conflicts by keeping the local side.
- Build: release-build lint, unit-test defaults, privacy gate wired into `check`, Gradle caching and parallelism.
- CI: pull request coverage, least-privilege token, timeouts, lint and privacy gate, report uploads.
- Dependabot for Gradle and GitHub Actions.
- Removed duplicate launcher vector (adaptive icon covers API 26+).
- Hardened `KeystoreCipher` buffer reads; ProGuard keeps readable crash line numbers.

## 0.1.0-phase1 (unreleased, unbuilt)
Initial foundation.
