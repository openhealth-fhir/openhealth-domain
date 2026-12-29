package us.myong.openhealth.domain.model

import java.time.LocalDate

public data class GoalFrequency(
    public val activity: GoalActivity,
    public val interval: GoalInterval,
) {
    public fun periodStart(date: LocalDate): LocalDate =
        when (interval) {
            GoalInterval.DAY -> date
            GoalInterval.WEEK -> date.minusDays(date.dayOfWeek.value - 1L)
            GoalInterval.MONTH -> date.withDayOfMonth(1)
        }
}
