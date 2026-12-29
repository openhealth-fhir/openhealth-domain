package us.myong.openhealth.domain.model

public data class PatientContact(
    public val relationships: ImmutableList<CodeableConcept>,
    public val name: PersonName? = null,
    public val contacts: ImmutableList<ContactPoint> = immutableListOf(),
    public val address: Address? = null,
    public val organization: OrganizationId? = null,
    public val period: ClinicalPeriod? = null,
) {
    init {
        require(name != null || contacts.isNotEmpty() || address != null || organization != null)
    }
}
