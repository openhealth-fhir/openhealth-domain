package us.myong.openhealth.domain.model

import java.time.LocalDate

public data class DiseaseMilestones(
    public val onset: LocalDate? = null,
    public val firstVisit: LocalDate? = null,
    public val estimated: LocalDate? = null,
    public val diagnosed: LocalDate? = null,
    public val improvement: LocalDate? = null,
    public val remission: LocalDate? = null,
    public val cured: LocalDate? = null,
    public val followUpUntil: LocalDate? = null,
) {
    init {
        val outcomes = listOfNotNull(improvement, remission, cured)
        require(onset == null || outcomes.none { it < onset })
        require(outcomes.zipWithNext().all { (first, second) -> first <= second })
    }
}
