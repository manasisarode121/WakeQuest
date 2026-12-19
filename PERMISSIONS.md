# Permission inventory
Phase 1 declares **no** permissions. Planned (requested in context, only when needed): SCHEDULE_EXACT_ALARM/USE_EXACT_ALARM, POST_NOTIFICATIONS, USE_FULL_SCREEN_INTENT, VIBRATE, RECEIVE_BOOT_COMPLETED, WAKE_LOCK, FOREGROUND_SERVICE (+typed variants), CAMERA, RECORD_AUDIO, ACTIVITY_RECOGNITION.
Forbidden list enforced by `verifyReleaseManifest` (see app/build.gradle.kts).
