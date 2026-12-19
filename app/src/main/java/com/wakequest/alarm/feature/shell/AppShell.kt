package com.wakequest.alarm.feature.shell

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.wakequest.alarm.R
import com.wakequest.alarm.feature.alarms.AlarmsScreen
import com.wakequest.alarm.feature.settings.SettingsScreen
import com.wakequest.alarm.navigation.TopLevelDestination

@Composable
fun AppShell() {
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    Scaffold(
        bottomBar = {
            NavigationBar {
                TopLevelDestination.entries.forEach { dest ->
                    val label = stringResource(dest.label)
                    NavigationBarItem(
                        selected = entry?.destination?.hierarchy?.any { it.route == dest.route } == true,
                        onClick = {
                            nav.navigate(dest.route) {
                                popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(dest.icon, contentDescription = label) },
                        label = { Text(label) },
                    )
                }
            }
        },
    ) { padding ->
        NavHost(nav, startDestination = TopLevelDestination.ALARM.route, modifier = Modifier.padding(padding)) {
            composable(TopLevelDestination.ALARM.route) { AlarmsScreen() }
            composable(TopLevelDestination.SLEEP.route) { PendingFeatureScreen(R.string.tab_sleep, R.string.coming_phase_sleep) }
            composable(TopLevelDestination.MORNING.route) { PendingFeatureScreen(R.string.tab_morning, R.string.coming_phase_morning) }
            composable(TopLevelDestination.REPORTS.route) { PendingFeatureScreen(R.string.tab_reports, R.string.coming_phase_reports) }
            composable(TopLevelDestination.SETTINGS.route) { SettingsScreen() }
        }
    }
}
