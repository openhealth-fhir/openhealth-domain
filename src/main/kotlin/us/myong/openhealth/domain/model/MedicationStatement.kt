package us.myong.openhealth.domain.model

public typealias MedicationStatementId = Id<MedicationStatement>

/** A reported history does not prove an administration or a prescription. */
public class MedicationStatement(
    id: MedicationStatementId = MedicationStatementId(),
    public val patientId: PatientId,
    public val medication: MedicationChoice,
    public val status: MedicationStatementStatus,
    public val effective: ClinicalTiming? = null,
    public val assertedAt: ClinicalTime? = null,
    public val reportedBy: InformationSource? = null,
    public val basedOn: MedicationRequestId? = null,
    public val encounterId: EncounterId? = null,
    public val statusReasons: ImmutableList<CodeableConcept> = immutableListOf(),
    public val dosages: ImmutableList<Dosage> = immutableListOf(),
) : AggregateRoot<MedicationStatement>(id)
