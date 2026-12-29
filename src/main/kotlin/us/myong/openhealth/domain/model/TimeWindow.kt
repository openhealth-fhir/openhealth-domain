package us.myong.openhealth.domain.model

public data class TimeWindow(
    public val start: java.time.OffsetDateTime,
    public val end: java.time.OffsetDateTime,
) {
    init {
        require(start.isBefore(end))
    }

    public fun overlaps(other: TimeWindow): Boolean = start.isBefore(other.end) && other.start.isBefore(end)

    public fun contains(other: TimeWindow): Boolean = !other.start.isBefore(start) && !other.end.isAfter(end)

    public val duration: java.time.Duration get() = java.time.Duration.between(start, end)
}
