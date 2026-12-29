package us.myong.openhealth.domain.model

public data class GoalTarget(
    public val measure: CodeableConcept,
    public val target: TargetValue,
    public val due: ClinicalDate? = null,
    public val frequency: GoalFrequency? = null,
) {
    init {
        require(frequency == null || (target is TargetValue.Count && target.number > 0))
    }
}
