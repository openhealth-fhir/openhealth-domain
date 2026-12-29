package us.myong.openhealth.domain.model

public data class ImmunizationForecast(
    public val status: CodeableConcept,
    public val vaccines: ImmutableList<CodeableConcept>,
    public val targetDisease: CodeableConcept? = null,
    public val due: ClinicalTime? = null,
    public val supportingDoses: ImmutableList<ImmunizationId> = immutableListOf(),
) {
    init {
        require(targetDisease != null || vaccines.isNotEmpty())
    }
}
