package us.myong.openhealth.domain.model

public data class PlanAction(
    public val code: Code,
    public val definition: Canonical,
    public val title: String,
    public val triggers: ImmutableList<ClinicalTrigger> = immutableListOf(),
) {
    init {
        require(title.isNotBlank())
    }
}
