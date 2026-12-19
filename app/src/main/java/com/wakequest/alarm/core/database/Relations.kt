package com.wakequest.alarm.core.database

import androidx.room.Embedded
import androidx.room.Relation

data class AlarmWithSchedule(
    @Embedded val alarm: AlarmEntity,
    @Relation(parentColumn = "id", entityColumn = "alarmId") val schedule: AlarmScheduleEntity?,
)
