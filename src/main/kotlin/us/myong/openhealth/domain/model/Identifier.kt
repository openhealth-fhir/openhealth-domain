package us.myong.openhealth.domain.model

/** A business identifier is meaningful within its issuing namespace, independently of a local record ID. */
public data class Identifier(
    public val value: String,
    public val system: Namespace? = null,
    public val use: IdentifierUse? = null,
    public val type: CodeableConcept? = null,
    public val period: ClinicalPeriod? = null,
    public val assigner: OrganizationId? = null,
) {
    init {
        require(value.isNotBlank())
    }
}
