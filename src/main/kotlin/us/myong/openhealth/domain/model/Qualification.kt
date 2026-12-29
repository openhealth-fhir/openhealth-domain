package us.myong.openhealth.domain.model

public data class Qualification(
    public val code: CodeableConcept,
    public val identifiers: ImmutableList<Identifier> = immutableListOf(),
    public val issuer: OrganizationId? = null,
    public val validDuring: ClinicalPeriod? = null,
)
