package us.myong.openhealth.domain.model

public data class Demographics(
    public val names: ImmutableList<PersonName> = immutableListOf(),
    public val gender: AdministrativeGender? = null,
    public val birthDate: ClinicalDate? = null,
    public val vitalStatus: VitalStatus? = null,
    public val multipleBirth: MultipleBirth? = null,
    public val maritalStatus: CodeableConcept? = null,
    public val addresses: ImmutableList<Address> = immutableListOf(),
    public val contacts: ImmutableList<ContactPoint> = immutableListOf(),
    public val communication: ImmutableList<PatientCommunication> = immutableListOf(),
) {
    public val personDetails: PersonDetails
        get() = PersonDetails(names, birthDate, gender, contacts, addresses)

    internal fun withPersonDetails(details: PersonDetails): Demographics =
        copy(
            names = details.names,
            birthDate = details.birthDate,
            gender = details.gender,
            contacts = details.contacts,
            addresses = details.addresses,
        )

    init {
        val death = (vitalStatus as? VitalStatus.Deceased)?.whenDied
        require(birthDate == null || death == null || !death.precedes(ClinicalTime.On(birthDate))) {
            "Death precedes birth"
        }
    }
}
