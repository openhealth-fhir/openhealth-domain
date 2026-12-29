package us.myong.openhealth.domain.model

import java.time.LocalTime

public data class Schedule(
    public val frequency: Frequency? = null,
    public val timesOfDay: ImmutableList<LocalTime> = immutableListOf(),
    public val bounds: ClinicalPeriod? = null,
    public val code: CodeableConcept? = null,
) {
    init {
        require(frequency != null || timesOfDay.isNotEmpty() || bounds != null || code != null)
    }
}
