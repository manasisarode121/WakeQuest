# Architecture (Phase 1)
Clean Architecture + MVVM + unidirectional data flow. Hilt DI. Single Gradle module `:app` for now,
organised by package: `core/*` (designsystem, database, preferences, security, di), `domain/*` (models, repository interfaces),
`data/*` (repository impls, mappers), `feature/*` (Compose screens + ViewModels), `navigation`.
**Deviation from spec §42:** the spec asks for feature-based modules; Phase 1 uses packages in one module to keep the first
build verifiable. Splitting into Gradle modules is planned once the alarm engine compiles.

Key decisions
- Alarm = configuration (`alarm`, `alarm_schedule`, `alarm_mission`, `mission_configuration`); each firing = `alarm_occurrence`.
- Times stored as local wall-clock (hour/minute) + recurrence rules; the UTC instant is resolved per occurrence with the zone at schedule time, so DST/time-zone changes are handled by recomputation (Phase 2).
- Occurrence history uses `ON DELETE SET_NULL` + snapshots so deleting/editing an alarm never erases history. `save()` updates in place (never REPLACE, which would trigger SET_NULL).
- Room schemas exported to `app/schemas`; no destructive migration fallback.
- Settings in DataStore; sensitive blobs will use `KeystoreCipher` (AES-256-GCM, non-exportable Keystore key, per-message nonce).
- Spec's AppSettingsEntity is intentionally replaced by DataStore.
