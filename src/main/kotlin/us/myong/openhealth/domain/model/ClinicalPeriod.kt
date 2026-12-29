package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

public data class ClinicalPeriod(
    public val start: ClinicalTime? = null,
    public val end: ClinicalTime? = null,
) : ClinicalTiming {
    init {
        require(start != null || end != null) { "An interval needs at least one bound" }
        require(start == null || end == null || !end.precedes(start)) { "End precedes start" }
    }

    /** Timestamp bounds compare instants. Date-only bounds use the caller's local calendar. */
    public fun includes(at: OffsetDateTime): Boolean {
        val begun =
            when (start) {
                null -> true
                is ClinicalTime.At -> !at.isBefore(start.timestamp)
                is ClinicalTime.On -> at.toLocalDate() >= start.date.earliest
            }
        val ended =
            when (end) {
                null -> false
                is ClinicalTime.At -> at.isAfter(end.timestamp)
                is ClinicalTime.On -> at.toLocalDate() > end.date.latest
            }
        return begun && !ended
    }
}
