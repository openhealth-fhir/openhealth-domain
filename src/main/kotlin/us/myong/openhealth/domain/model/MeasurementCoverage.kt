package us.myong.openhealth.domain.model

import java.time.LocalDate
import java.time.OffsetDateTime

public data class MeasurementCoverage(
    public val first: OffsetDateTime,
    public val last: OffsetDateTime,
    public val firstLocalDate: LocalDate,
    public val lastLocalDate: LocalDate,
) {
    init {
        require(!last.isBefore(first) && lastLocalDate >= firstLocalDate)
    }
}
