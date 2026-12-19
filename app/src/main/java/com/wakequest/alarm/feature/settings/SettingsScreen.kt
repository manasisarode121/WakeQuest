package com.wakequest.alarm.feature.settings

import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.border
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.wakequest.alarm.R
import com.wakequest.alarm.core.designsystem.WakeQuestColors
import com.wakequest.alarm.domain.models.ThemeMode

private val themeLabels = listOf(
    ThemeMode.SYSTEM to R.string.theme_system, ThemeMode.LIGHT to R.string.theme_light,
    ThemeMode.DARK to R.string.theme_dark, ThemeMode.AMOLED to R.string.theme_amoled,
)
private val accentLabels = listOf(R.string.accent_coral, R.string.accent_amber, R.string.accent_teal, R.string.accent_indigo)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(vm: SettingsViewModel = hiltViewModel()) {
    val prefs by vm.appearance.collectAsStateWithLifecycle()
    Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(stringResource(R.string.tab_settings), style = MaterialTheme.typography.headlineMedium)
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(stringResource(R.string.settings_appearance), style = MaterialTheme.typography.titleMedium)
                Text(stringResource(R.string.settings_theme), style = MaterialTheme.typography.labelLarge)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    themeLabels.forEach { (mode, label) ->
                        FilterChip(selected = prefs.themeMode == mode, onClick = { vm.setTheme(mode) }, label = { Text(stringResource(label)) })
                    }
                }
                Text(stringResource(R.string.settings_accent), style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    WakeQuestColors.Accents.forEachIndexed { i, argb ->
                        val name = stringResource(accentLabels[i])
                        val selected = prefs.accentArgb == argb
                        Row(
                            Modifier.size(48.dp)
                                .background(Color(argb), CircleShape)
                                .border(BorderStroke(if (selected) 3.dp else 1.dp, MaterialTheme.colorScheme.outline), CircleShape)
                                .semantics { contentDescription = name; role = Role.RadioButton; this.selected = selected }
                                .clickable { vm.setAccent(argb) },
                        ) {}
                    }
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(stringResource(R.string.settings_high_contrast))
                    Switch(checked = prefs.highContrast, onCheckedChange = vm::setHighContrast)
                }
            }
        }
        Text(stringResource(R.string.settings_privacy_note), style = MaterialTheme.typography.bodyMedium)
    }
}
