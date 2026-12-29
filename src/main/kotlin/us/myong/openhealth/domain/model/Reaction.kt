package us.myong.openhealth.domain.model

public data class Reaction(
    public val manifestations: ImmutableList<CodeableConcept>,
    public val substance: CodeableConcept? = null,
    public val severity: ReactionSeverity? = null,
    public val onset: ClinicalTime? = null,
    public val exposureRoute: CodeableConcept? = null,
    public val description: String? = null,
) {
    init {
        require(manifestations.isNotEmpty())
        require(description == null || description.isNotBlank())
    }
}
