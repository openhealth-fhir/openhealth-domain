package us.myong.openhealth.domain.model

public typealias MedicationAdministrationId = Id<MedicationAdministration>

public class MedicationAdministration(
    id: MedicationAdministrationId = MedicationAdministrationId(),
    public val patientId: PatientId,
    public val medication: MedicationChoice,
    public val status: AdministrationStatus,
    public val effective: ClinicalTiming,
    public val requestId: MedicationRequestId? = null,
    public val encounterId: EncounterId? = null,
    public val statusReasons: ImmutableList<CodeableConcept> = immutableListOf(),
    public val performers: ImmutableList<CareProvider> = immutableListOf(),
    public val dose: AdministeredDose? = null,
) : AggregateRoot<MedicationAdministration>(id) {
    init {
        require(status != AdministrationStatus.NOT_DONE || dose == null)
    }
}
