package us.myong.openhealth.domain.model

import java.time.LocalDate
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.ZoneOffset

/** Compare against the source calendar day without inventing a day for a partial date. */
public fun ClinicalTiming.includes(date: LocalDate): Boolean =
    when (this) {
        is ClinicalTime.At -> date == timestamp.toLocalDate()
        is ClinicalTime.On -> date in this.date.earliest..this.date.latest
        is ClinicalPeriod -> {
            val first = start?.calendarBound(false)
            val last = end?.calendarBound(true)
            (first == null || !date.isBefore(first)) && (last == null || !date.isAfter(last))
        }
    }

private fun ClinicalTime.calendarBound(last: Boolean): LocalDate =
    when (this) {
        is ClinicalTime.At -> timestamp.toLocalDate()
        is ClinicalTime.On -> if (last) date.latest else date.earliest
    }

/** Precision and offset belong to the source. Partial dates do not denote midnight in a default zone. */
public sealed interface ClinicalTime : ClinicalTiming {
    public data class On(
        public val date: ClinicalDate,
    ) : ClinicalTime

    public data class At(
        public val timestamp: OffsetDateTime,
    ) : ClinicalTime
}

/** A date has no zone. In mixed comparisons allow the full range of source offsets. */
internal fun ClinicalTime.precedes(other: ClinicalTime): Boolean =
    when (this) {
        is ClinicalTime.At ->
            when (other) {
                is ClinicalTime.At -> timestamp.isBefore(other.timestamp)
                is ClinicalTime.On -> {
                    val earliest =
                        other.date.earliest
                            .atStartOfDay()
                            .atOffset(ZoneOffset.ofHours(14))
                    timestamp.isBefore(earliest)
                }
            }
        is ClinicalTime.On ->
            when (other) {
                is ClinicalTime.On -> date.latest < other.date.earliest
                is ClinicalTime.At -> {
                    val latest = date.latest.atTime(LocalTime.MAX).atOffset(ZoneOffset.ofHours(-14))
                    latest.isBefore(other.timestamp)
                }
            }
    }
