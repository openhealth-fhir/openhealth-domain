package us.myong.openhealth.domain.model

public data class EncounterFinished(
    public val encounterId: EncounterId,
    public val patientId: PatientId,
    public val endedAt: ClinicalTime,
) : DomainEvent<Encounter> {
    override val aggregateId: EncounterId get() = encounterId
}
