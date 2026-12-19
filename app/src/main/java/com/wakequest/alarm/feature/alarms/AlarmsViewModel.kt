package com.wakequest.alarm.feature.alarms

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wakequest.alarm.domain.repositories.AlarmRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class AlarmsUiState(val count: Int = 0)

@HiltViewModel
class AlarmsViewModel @Inject constructor(alarms: AlarmRepository) : ViewModel() {
    val state: StateFlow<AlarmsUiState> = alarms.observeAlarms()
        .map { AlarmsUiState(it.size) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AlarmsUiState())
}
