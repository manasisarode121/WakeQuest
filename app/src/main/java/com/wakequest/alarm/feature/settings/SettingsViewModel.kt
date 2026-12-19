package com.wakequest.alarm.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wakequest.alarm.domain.models.AppearancePrefs
import com.wakequest.alarm.domain.models.ThemeMode
import com.wakequest.alarm.domain.repositories.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(private val repo: SettingsRepository) : ViewModel() {
    val appearance: StateFlow<AppearancePrefs> =
        repo.appearance.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppearancePrefs())

    fun setTheme(mode: ThemeMode) = viewModelScope.launch { repo.setThemeMode(mode) }
    fun setAccent(argb: Int) = viewModelScope.launch { repo.setAccent(argb) }
    fun setHighContrast(on: Boolean) = viewModelScope.launch { repo.setHighContrast(on) }
}
