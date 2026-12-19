package com.wakequest.alarm.core.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.wakequest.alarm.domain.models.AppearancePrefs
import com.wakequest.alarm.domain.models.ThemeMode
import com.wakequest.alarm.domain.repositories.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val store: DataStore<Preferences>,
) : SettingsRepository {
    private object Keys {
        val theme = stringPreferencesKey("theme_mode")
        val accent = intPreferencesKey("accent_argb")
        val contrast = booleanPreferencesKey("high_contrast")
    }

    override val appearance: Flow<AppearancePrefs> = store.data.map { p ->
        AppearancePrefs(
            themeMode = p[Keys.theme]?.let { runCatching { ThemeMode.valueOf(it) }.getOrNull() } ?: ThemeMode.SYSTEM,
            accentArgb = p[Keys.accent] ?: AppearancePrefs.DEFAULT_ACCENT,
            highContrast = p[Keys.contrast] ?: false,
        )
    }

    override suspend fun setThemeMode(mode: ThemeMode) { store.edit { it[Keys.theme] = mode.name } }
    override suspend fun setAccent(argb: Int) { store.edit { it[Keys.accent] = argb } }
    override suspend fun setHighContrast(enabled: Boolean) { store.edit { it[Keys.contrast] = enabled } }
}
