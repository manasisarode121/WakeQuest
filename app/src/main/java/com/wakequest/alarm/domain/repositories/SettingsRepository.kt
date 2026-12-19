package com.wakequest.alarm.domain.repositories

import com.wakequest.alarm.domain.models.AppearancePrefs
import com.wakequest.alarm.domain.models.ThemeMode
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val appearance: Flow<AppearancePrefs>
    suspend fun setThemeMode(mode: ThemeMode)
    suspend fun setAccent(argb: Int)
    suspend fun setHighContrast(enabled: Boolean)
}
