package us.myong.openhealth.domain.model

import java.math.BigDecimal
import java.time.Duration

public data class DailyEntry(
    public val weightKg: BigDecimal? = null,
    public val sleep: Duration? = null,
    public val mood: Int? = null,
    public val energy: Int? = null,
    public val notes: String? = null,
    public val tags: ImmutableList<Code> = immutableListOf(),
    public val symptoms: ImmutableList<SymptomEntry> = immutableListOf(),
) {
    init {
        require(
            weightKg != null ||
                sleep != null ||
                mood != null ||
                energy != null ||
                notes != null ||
                symptoms.isNotEmpty(),
        )
        require(symptoms.distinct().size == symptoms.size)
        require(weightKg == null || weightKg.signum() > 0)
        require(sleep == null || (!sleep.isNegative && sleep <= Duration.ofDays(1)))
        require(mood == null || mood in 1..5)
        require(energy == null || energy in 1..5)
        require(notes == null || notes.isNotBlank())
        require(tags.distinct().size == tags.size)
    }
}
