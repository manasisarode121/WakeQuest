package com.wakequest.alarm.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Alarm
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Bedtime
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.ui.graphics.vector.ImageVector
import com.wakequest.alarm.R

enum class TopLevelDestination(val route: String, @StringRes val label: Int, val icon: ImageVector) {
    ALARM("alarm", R.string.tab_alarm, Icons.Outlined.Alarm),
    SLEEP("sleep", R.string.tab_sleep, Icons.Outlined.Bedtime),
    MORNING("morning", R.string.tab_morning, Icons.Outlined.WbSunny),
    REPORTS("reports", R.string.tab_reports, Icons.Outlined.BarChart),
    SETTINGS("settings", R.string.tab_settings, Icons.Outlined.Settings),
}
