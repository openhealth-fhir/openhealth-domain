package us.myong.openhealth.domain.model

import java.time.LocalDate

public data class FollowUp(
    public val nextVisit: LocalDate,
    public val notes: String? = null,
) {
    public fun isOverdue(on: LocalDate): Boolean = nextVisit < on
}
