package us.myong.openhealth.domain.model

/** An institution may be known locally, by its supplied name, or both. */
public data class ReferralInstitution(
    public val id: OrganizationId? = null,
    public val name: String? = null,
    public val doctor: DoctorAssignment? = null,
) {
    init {
        require(id != null || name != null) { "An institution ID or name is required" }
        require(doctor == null || doctor.facilityId == id)
        require(name == null || name.isNotBlank()) { "Institution name must not be blank" }
    }
}
