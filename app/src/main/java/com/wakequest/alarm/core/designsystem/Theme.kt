package com.wakequest.alarm.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.wakequest.alarm.domain.models.AppearancePrefs
import com.wakequest.alarm.domain.models.ThemeMode

object WakeQuestColors {
    val Navy = Color(0xFF14213D)
    val NavyDeep = Color(0xFF0B1226)
    val Cream = Color(0xFFFFF8F0)
    val AmoledBlack = Color(0xFF000000)
    /** Selectable accents offered in Settings. */
    val Accents = listOf(0xFFFF6B4A, 0xFFFFB347, 0xFF1FA89A, 0xFF5B6CFF).map { it.toInt() }
}

private fun onColorFor(c: Color) = if (c.luminance() > 0.5f) Color.Black else Color.White

fun wakeQuestColorScheme(prefs: AppearancePrefs, systemDark: Boolean): ColorScheme {
    val accent = Color(prefs.accentArgb)
    val dark = when (prefs.themeMode) {
        ThemeMode.SYSTEM -> systemDark
        ThemeMode.LIGHT -> false
        ThemeMode.DARK, ThemeMode.AMOLED -> true
    }
    val hc = prefs.highContrast
    return if (dark) {
        val bg = if (prefs.themeMode == ThemeMode.AMOLED) WakeQuestColors.AmoledBlack else WakeQuestColors.NavyDeep
        val surface = if (prefs.themeMode == ThemeMode.AMOLED) Color(0xFF0A0A0A) else WakeQuestColors.Navy
        darkColorScheme(
            primary = accent, onPrimary = onColorFor(accent),
            background = bg, onBackground = if (hc) Color.White else Color(0xFFF1EDE6),
            surface = surface, onSurface = if (hc) Color.White else Color(0xFFF1EDE6),
            surfaceVariant = if (hc) Color(0xFF2A2A2A) else Color(0xFF1F2E55),
            onSurfaceVariant = if (hc) Color.White else Color(0xFFC9CCD6),
            outline = if (hc) Color.White else Color(0xFF6B7491),
        )
    } else {
        lightColorScheme(
            primary = accent, onPrimary = onColorFor(accent),
            background = WakeQuestColors.Cream, onBackground = if (hc) Color.Black else Color(0xFF1A1A24),
            surface = Color.White, onSurface = if (hc) Color.Black else Color(0xFF1A1A24),
            surfaceVariant = if (hc) Color(0xFFE0E0E0) else Color(0xFFF5E9DC),
            onSurfaceVariant = if (hc) Color.Black else Color(0xFF4A4A58),
            outline = if (hc) Color.Black else Color(0xFF8A8497),
        )
    }
}

private val WakeQuestTypography = Typography(
    displayLarge = TextStyle(fontSize = 64.sp, fontWeight = FontWeight.Light, letterSpacing = (-1).sp), // alarm time
    headlineMedium = TextStyle(fontSize = 28.sp, fontWeight = FontWeight.SemiBold),
    titleMedium = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Medium),
    bodyLarge = TextStyle(fontSize = 16.sp),
    bodyMedium = TextStyle(fontSize = 14.sp),
    labelLarge = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium),
)

@Composable
fun WakeQuestTheme(appearance: AppearancePrefs = AppearancePrefs(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = wakeQuestColorScheme(appearance, isSystemInDarkTheme()),
        typography = WakeQuestTypography,
        content = content,
    )
}
