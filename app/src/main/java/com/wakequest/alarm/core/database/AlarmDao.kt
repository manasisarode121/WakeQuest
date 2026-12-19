package com.wakequest.alarm.core.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AlarmDao {
    @Transaction
    @Query("SELECT * FROM alarm ORDER BY hour, minute")
    fun observeAll(): Flow<List<AlarmWithSchedule>>

    @Transaction
    @Query("SELECT * FROM alarm WHERE id = :id")
    suspend fun get(id: String): AlarmWithSchedule?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSchedule(schedule: AlarmScheduleEntity)

    /**
     * Upsert must be UPDATE-in-place for the alarm row: REPLACE deletes then inserts, which would
     * fire ON DELETE SET_NULL and orphan occurrence history. See [AlarmRepositoryImpl.save].
     */
    @Query("UPDATE alarm SET label=:label, hour=:hour, minute=:minute, enabled=:enabled, updatedAtUtcMillis=:updated WHERE id=:id")
    suspend fun updateAlarm(id: String, label: String, hour: Int, minute: Int, enabled: Boolean, updated: Long): Int

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAlarm(alarm: AlarmEntity)

    @Query("DELETE FROM alarm WHERE id = :id")
    suspend fun delete(id: String)
}

@Dao
interface OccurrenceDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIfAbsent(occurrence: AlarmOccurrenceEntity): Long

    @Query("SELECT * FROM alarm_occurrence WHERE state = :state ORDER BY scheduledAtUtcMillis")
    suspend fun byState(state: String): List<AlarmOccurrenceEntity>

    @Query("UPDATE alarm_occurrence SET state=:state, updatedAtUtcMillis=:updated WHERE id=:id")
    suspend fun setState(id: String, state: String, updated: Long)
}

@Dao
interface DiagnosticDao {
    @Insert suspend fun insert(event: DiagnosticEventEntity)
    @Query("SELECT * FROM diagnostic_event ORDER BY timestampUtcMillis DESC LIMIT :limit")
    fun recent(limit: Int): Flow<List<DiagnosticEventEntity>>
    @Query("DELETE FROM diagnostic_event WHERE timestampUtcMillis < :cutoff")
    suspend fun purgeOlderThan(cutoff: Long)
}
