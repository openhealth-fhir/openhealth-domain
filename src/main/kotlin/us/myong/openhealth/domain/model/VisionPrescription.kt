package us.myong.openhealth.domain.model

public typealias VisionPrescriptionId = Id<VisionPrescription>

public class VisionPrescription(
    id: VisionPrescriptionId = VisionPrescriptionId(),
    public val patientId: PatientId,
    public val status: FinancialStatus,
    public val created: ClinicalTime,
    public val written: ClinicalTime,
    public val prescriber: CareProvider,
    public val lenses: ImmutableList<LensSpecification>,
    public val encounterId: EncounterId? = null,
) : AggregateRoot<VisionPrescription>(id) {
    init {
        require(lenses.isNotEmpty())
    }
}
