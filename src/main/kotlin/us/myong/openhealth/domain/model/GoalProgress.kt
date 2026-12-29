package us.myong.openhealth.domain.model

import java.math.BigDecimal
import java.time.LocalDate

/** The rounded percentage is for presentation. Completion uses the exact measured values. */
@ConsistentCopyVisibility
public data class GoalProgress internal constructor(
    public val subject: PersonalSubject,
    public val goalId: GoalId,
    public val target: GoalTarget,
    public val date: LocalDate,
    public val current: BigDecimal,
    public val percentage: BigDecimal,
    public val reached: Boolean,
    public val trend: GoalTrend,
) {
    init {
        require(percentage >= BigDecimal.ZERO && percentage <= BigDecimal("100"))
    }
}
