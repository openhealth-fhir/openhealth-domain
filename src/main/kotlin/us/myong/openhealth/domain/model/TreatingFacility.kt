package us.myong.openhealth.domain.model

public data class TreatingFacility(
    public val name: String,
    public val organization: OrganizationId? = null,
    public val ykiho: Identifier? = null,
    public val physicianName: String? = null,
    public val doctor: DoctorAssignment? = null,
) {
    init {
        require(name.isNotBlank())
        require(physicianName == null || physicianName.isNotBlank())
        require(doctor == null || organization == doctor.facilityId)
    }
}
