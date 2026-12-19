package com.wakequest.alarm

import com.wakequest.alarm.core.database.AlarmWithSchedule
import com.wakequest.alarm.data.mappers.toDays
import com.wakequest.alarm.data.mappers.toDomain
import com.wakequest.alarm.data.mappers.toEntity
import com.wakequest.alarm.data.mappers.toMask
import com.wakequest.alarm.data.mappers.toScheduleEntity
import com.wakequest.alarm.domain.models.Alarm
import com.wakequest.alarm.domain.models.Recurrence
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

class AlarmMapperTest {
    @Test fun daysMaskRoundTrips() {
        val days = setOf(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.SUNDAY)
        assertEquals(days, days.toMask().toDays())
        assertEquals(0b1000101, days.toMask())
    }

    @Test fun weeklyAlarmRoundTrips() {
        val a = Alarm(
            id = "a1", label = "Gym", time = LocalTime.of(6, 30), enabled = true,
            recurrence = Recurrence.Weekly(setOf(DayOfWeek.TUESDAY, DayOfWeek.FRIDAY)),
            startDate = LocalDate.of(2026, 1, 1), skipUntil = LocalDate.of(2026, 2, 3),
        )
        val back = AlarmWithSchedule(a.toEntity(1_000L), a.toScheduleEntity()).toDomain()
        assertEquals(a, back)
    }

    @Test fun missingScheduleDegradesToOneTime() {
        val a = Alarm("a2", "", LocalTime.of(7, 0), false, Recurrence.OneTime)
        assertEquals(Recurrence.OneTime, AlarmWithSchedule(a.toEntity(0L), null).toDomain().recurrence)
    }

    @Test fun onDateRoundTrips() {
        val a = Alarm("a3", "Flight", LocalTime.of(4, 15), true, Recurrence.OnDate(LocalDate.of(2026, 12, 24)))
        assertEquals(a, AlarmWithSchedule(a.toEntity(0L), a.toScheduleEntity()).toDomain())
    }
}
