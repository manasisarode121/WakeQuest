package com.wakequest.alarm.data.repositories

import androidx.room.withTransaction
import com.wakequest.alarm.core.database.WakeQuestDatabase
import com.wakequest.alarm.data.mappers.toDomain
import com.wakequest.alarm.data.mappers.toEntity
import com.wakequest.alarm.data.mappers.toScheduleEntity
import com.wakequest.alarm.domain.models.Alarm
import com.wakequest.alarm.domain.repositories.AlarmRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Clock
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AlarmRepositoryImpl @Inject constructor(
    private val db: WakeQuestDatabase,
    private val clock: Clock,
) : AlarmRepository {
    private val dao get() = db.alarmDao()

    override fun observeAlarms(): Flow<List<Alarm>> = dao.observeAll().map { rows -> rows.map { it.toDomain() } }

    override suspend fun get(id: String): Alarm? = dao.get(id)?.toDomain()

    override suspend fun save(alarm: Alarm) {
        val now = clock.millis()
        db.withTransaction {
            // UPDATE in place; falling back to INSERT. REPLACE would trigger ON DELETE SET_NULL on history.
            val updated = dao.updateAlarm(alarm.id, alarm.label, alarm.time.hour, alarm.time.minute, alarm.enabled, now)
            if (updated == 0) dao.insertAlarm(alarm.toEntity(now))
            dao.upsertSchedule(alarm.toScheduleEntity())
        }
    }

    override suspend fun delete(id: String) = dao.delete(id)
}
