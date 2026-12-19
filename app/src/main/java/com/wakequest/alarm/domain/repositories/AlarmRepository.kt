package com.wakequest.alarm.domain.repositories

import com.wakequest.alarm.domain.models.Alarm
import kotlinx.coroutines.flow.Flow

interface AlarmRepository {
    fun observeAlarms(): Flow<List<Alarm>>
    suspend fun get(id: String): Alarm?
    /** Atomically replaces the alarm and its schedule. */
    suspend fun save(alarm: Alarm)
    /** Deletes the alarm; occurrence history is retained (alarm reference set to null). */
    suspend fun delete(id: String)
}
