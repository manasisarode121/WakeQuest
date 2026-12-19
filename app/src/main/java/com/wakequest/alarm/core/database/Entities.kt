package com.wakequest.alarm.core.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/** Alarm configuration. Times are LOCAL wall-clock; occurrences carry the resolved UTC instant. */
@Entity(tableName = "alarm")
data class AlarmEntity(
    @PrimaryKey val id: String,
    val label: String,
    val hour: Int,
    val minute: Int,
    val enabled: Boolean,
    val createdAtUtcMillis: Long,
    val updatedAtUtcMillis: Long,
)

@Entity(
    tableName = "alarm_schedule",
    foreignKeys = [ForeignKey(AlarmEntity::class, ["id"], ["alarmId"], onDelete = ForeignKey.CASCADE)],
)
data class AlarmScheduleEntity(
    @PrimaryKey val alarmId: String,
    /** ONE_TIME, DAILY, WEEKLY, ON_DATE */
    val type: String,
    /** Bit 0 = Monday … bit 6 = Sunday (ISO). Only for WEEKLY. */
    val daysMask: Int,
    val onDateEpochDay: Long?,
    val startEpochDay: Long?,
    val endEpochDay: Long?,
    val skipUntilEpochDay: Long?,
    val vacationStartEpochDay: Long?,
    val vacationEndEpochDay: Long?,
)

@Entity(
    tableName = "alarm_mission",
    foreignKeys = [ForeignKey(AlarmEntity::class, ["id"], ["alarmId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index("alarmId"), Index(value = ["alarmId", "position"], unique = true)],
)
data class AlarmMissionEntity(
    @PrimaryKey val id: String,
    val alarmId: String,
    val missionType: String,
    val position: Int,
    val difficulty: Int,
)

@Entity(
    tableName = "mission_configuration",
    foreignKeys = [ForeignKey(AlarmMissionEntity::class, ["id"], ["alarmMissionId"], onDelete = ForeignKey.CASCADE)],
)
data class MissionConfigurationEntity(
    @PrimaryKey val alarmMissionId: String,
    val schemaVersion: Int,
    /** Mission-specific settings serialised as JSON. Must never contain barcode payloads or photos. */
    val configJson: String,
)

/**
 * One scheduled firing of an alarm. History must survive alarm edits/deletion, so the alarm
 * reference is SET_NULL and key display fields are snapshotted.
 */
@Entity(
    tableName = "alarm_occurrence",
    foreignKeys = [ForeignKey(AlarmEntity::class, ["id"], ["alarmId"], onDelete = ForeignKey.SET_NULL)],
    indices = [Index("alarmId"), Index(value = ["alarmId", "scheduledAtUtcMillis"], unique = true), Index("state")],
)
data class AlarmOccurrenceEntity(
    @PrimaryKey val id: String,
    val alarmId: String?,
    val scheduledAtUtcMillis: Long,
    val zoneId: String,
    /** Name of domain AlarmState. */
    val state: String,
    val labelSnapshot: String,
    val localHourSnapshot: Int,
    val localMinuteSnapshot: Int,
    val updatedAtUtcMillis: Long,
)

/** Non-sensitive operational log for the reliability centre. Never store labels, payloads or paths. */
@Entity(tableName = "diagnostic_event", indices = [Index("timestampUtcMillis")])
data class DiagnosticEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestampUtcMillis: Long,
    val category: String,
    val message: String,
)
