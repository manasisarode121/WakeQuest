package com.wakequest.alarm.data.mappers

import com.wakequest.alarm.core.database.AlarmEntity
import com.wakequest.alarm.core.database.AlarmScheduleEntity
import com.wakequest.alarm.core.database.AlarmWithSchedule
import com.wakequest.alarm.domain.models.Alarm
import com.wakequest.alarm.domain.models.Recurrence
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

internal fun Set<DayOfWeek>.toMask(): Int = fold(0) { acc, d -> acc or (1 shl (d.value - 1)) }
internal fun Int.toDays(): Set<DayOfWeek> = DayOfWeek.entries.filter { this and (1 shl (it.value - 1)) != 0 }.toSet()

private fun Long?.day(): LocalDate? = this?.let(LocalDate::ofEpochDay)

fun AlarmWithSchedule.toDomain(): Alarm {
    val s = schedule
    val recurrence = when (s?.type) {
        "DAILY" -> Recurrence.Daily
        "WEEKLY" -> s.daysMask.toDays().takeIf { it.isNotEmpty() }?.let { Recurrence.Weekly(it) } ?: Recurrence.OneTime
        "ON_DATE" -> s.onDateEpochDay?.let { Recurrence.OnDate(LocalDate.ofEpochDay(it)) } ?: Recurrence.OneTime
        else -> Recurrence.OneTime
    }
    return Alarm(
        id = alarm.id, label = alarm.label, time = LocalTime.of(alarm.hour, alarm.minute),
        enabled = alarm.enabled, recurrence = recurrence,
        startDate = s?.startEpochDay.day(), endDate = s?.endEpochDay.day(), skipUntil = s?.skipUntilEpochDay.day(),
        vacationStart = s?.vacationStartEpochDay.day(), vacationEnd = s?.vacationEndEpochDay.day(),
    )
}

fun Alarm.toEntity(nowUtcMillis: Long, createdAt: Long = nowUtcMillis) =
    AlarmEntity(id, label, time.hour, time.minute, enabled, createdAt, nowUtcMillis)

fun Alarm.toScheduleEntity() = AlarmScheduleEntity(
    alarmId = id,
    type = when (recurrence) {
        Recurrence.OneTime -> "ONE_TIME"; Recurrence.Daily -> "DAILY"
        is Recurrence.Weekly -> "WEEKLY"; is Recurrence.OnDate -> "ON_DATE"
    },
    daysMask = (recurrence as? Recurrence.Weekly)?.days?.toMask() ?: 0,
    onDateEpochDay = (recurrence as? Recurrence.OnDate)?.date?.toEpochDay(),
    startEpochDay = startDate?.toEpochDay(), endEpochDay = endDate?.toEpochDay(),
    skipUntilEpochDay = skipUntil?.toEpochDay(),
    vacationStartEpochDay = vacationStart?.toEpochDay(), vacationEndEpochDay = vacationEnd?.toEpochDay(),
)
