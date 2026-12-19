package com.wakequest.alarm.domain.models

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

/** Recurrence is expressed as local calendar rules, never as fixed UTC offsets, so DST/time-zone changes are handled at scheduling time. */
sealed interface Recurrence {
    data object OneTime : Recurrence
    data object Daily : Recurrence
    data class Weekly(val days: Set<DayOfWeek>) : Recurrence {
        init { require(days.isNotEmpty()) { "Weekly recurrence needs at least one day" } }
    }
    data class OnDate(val date: LocalDate) : Recurrence
}

data class Alarm(
    val id: String,
    val label: String,
    val time: LocalTime,
    val enabled: Boolean,
    val recurrence: Recurrence,
    val startDate: LocalDate? = null,
    val endDate: LocalDate? = null,
    val skipUntil: LocalDate? = null,
    val vacationStart: LocalDate? = null,
    val vacationEnd: LocalDate? = null,
)

/** Lifecycle from the specification. Persisted by name; do not rename values. */
enum class AlarmState {
    SCHEDULED, RINGING, MISSION_IN_PROGRESS, DISMISSED, WAKE_CHECK_PENDING, COMPLETED,
    SNOOZED, RECHECK_RINGING, EMERGENCY_DISMISSED, MISSED, CANCELLED, FAILED
}
