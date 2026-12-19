package com.wakequest.alarm.domain.models

enum class ThemeMode { SYSTEM, LIGHT, DARK, AMOLED }

data class AppearancePrefs(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    /** ARGB accent colour. */
    val accentArgb: Int = DEFAULT_ACCENT,
    val highContrast: Boolean = false,
) {
    companion object { const val DEFAULT_ACCENT: Int = 0xFFFF6B4A.toInt() }
}
