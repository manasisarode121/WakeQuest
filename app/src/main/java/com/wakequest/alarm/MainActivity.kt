package com.wakequest.alarm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.wakequest.alarm.core.designsystem.WakeQuestTheme
import com.wakequest.alarm.feature.shell.AppShell
import com.wakequest.alarm.feature.shell.ThemeViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: ThemeViewModel = hiltViewModel()
            val prefs by vm.appearance.collectAsStateWithLifecycle()
            WakeQuestTheme(appearance = prefs) { AppShell() }
        }
    }
}
