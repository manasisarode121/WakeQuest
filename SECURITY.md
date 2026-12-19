# Security
Implemented (by design, unverified until built): no INTERNET permission, backups disabled (`allowBackup=false`, empty extraction rules), release R8 + shrink + non-debuggable, log stripping rule, no debug-signing fallback, Keystore AES-256-GCM helper, no destructive DB migration, parameterised Room queries, single exported component (launcher activity).
**Not yet performed:** Lint, MobSF, dependency scanning, APK inspection, network monitoring. No scan results exist; none are claimed.
