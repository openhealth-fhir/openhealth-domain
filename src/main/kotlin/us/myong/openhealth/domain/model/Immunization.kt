package us.myong.openhealth.domain.model

public typealias ImmunizationId = Id<Immunization>

public class Immunization(
    id: ImmunizationId = ImmunizationId(),
    public val patientId: PatientId,
    public val vaccine: CodeableConcept,
    public val status: ImmunizationStatus,
    public val occurrence: ImmunizationOccurrence,
    public val statusReason: CodeableConcept? = null,
    public val encounterId: EncounterId? = null,
    public val primarySource: Boolean? = null,
    public val manufacturer: OrganizationId? = null,
    public val batch: Batch? = null,
    public val dose: Quantity? = null,
    public val route: CodeableConcept? = null,
    public val site: CodeableConcept? = null,
    public val performers: ImmutableList<CareProvider> = immutableListOf(),
    public val protocols: ImmutableList<VaccinationProtocol> = immutableListOf(),
) : AggregateRoot<Immunization>(id) {
    init {
        require(status != ImmunizationStatus.NOT_DONE || dose == null)
        dose?.requirePositiveAmount()
    }
}
