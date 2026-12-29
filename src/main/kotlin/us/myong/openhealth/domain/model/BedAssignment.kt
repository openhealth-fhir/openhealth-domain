package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

public data class BedAssignment(
    public val bed: LocationId,
    public val from: OffsetDateTime,
    public val until: OffsetDateTime? = null,
) {
    init {
        require(until == null || until.isAfter(from))
    }
}
