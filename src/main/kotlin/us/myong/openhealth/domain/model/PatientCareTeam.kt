package us.myong.openhealth.domain.model

public data class PatientCareTeam(
    public val emergencyContacts: ImmutableList<PatientContact> = immutableListOf(),
    public val generalPractitioners: ImmutableList<CareProvider> = immutableListOf(),
    public val managingOrganization: OrganizationId? = null,
) {
    init {
        require(emergencyContacts.distinct().size == emergencyContacts.size)
        require(generalPractitioners.distinct().size == generalPractitioners.size)
    }
}
