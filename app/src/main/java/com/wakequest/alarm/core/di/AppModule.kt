package com.wakequest.alarm.core.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.room.Room
import com.wakequest.alarm.core.database.WakeQuestDatabase
import com.wakequest.alarm.core.preferences.SettingsRepositoryImpl
import com.wakequest.alarm.data.repositories.AlarmRepositoryImpl
import com.wakequest.alarm.domain.repositories.AlarmRepository
import com.wakequest.alarm.domain.repositories.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import java.time.Clock
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton
    fun database(@ApplicationContext ctx: Context): WakeQuestDatabase =
        // No fallbackToDestructiveMigration: schema changes require explicit, tested migrations.
        Room.databaseBuilder(ctx, WakeQuestDatabase::class.java, WakeQuestDatabase.NAME).build()

    @Provides @Singleton
    fun preferencesStore(@ApplicationContext ctx: Context): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)) {
            ctx.preferencesDataStoreFile("settings")
        }

    @Provides @Singleton fun clock(): Clock = Clock.systemUTC()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class BindingsModule {
    @Binds abstract fun alarms(impl: AlarmRepositoryImpl): AlarmRepository
    @Binds abstract fun settings(impl: SettingsRepositoryImpl): SettingsRepository
}
