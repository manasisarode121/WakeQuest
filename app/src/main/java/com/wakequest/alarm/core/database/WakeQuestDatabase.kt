package com.wakequest.alarm.core.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        AlarmEntity::class, AlarmScheduleEntity::class, AlarmMissionEntity::class,
        MissionConfigurationEntity::class, AlarmOccurrenceEntity::class, DiagnosticEventEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class WakeQuestDatabase : RoomDatabase() {
    abstract fun alarmDao(): AlarmDao
    abstract fun occurrenceDao(): OccurrenceDao
    abstract fun diagnosticDao(): DiagnosticDao

    companion object { const val NAME = "wakequest.db" }
}
