package com.wakequest.alarm.feature.shell

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wakequest.alarm.domain.models.AppearancePrefs
import com.wakequest.alarm.domain.repositories.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ThemeViewModel @Inject constructor(settings: SettingsRepository) : ViewModel() {
    val appearance: StateFlow<AppearancePrefs> =
        settings.appearance.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppearancePrefs())
}
