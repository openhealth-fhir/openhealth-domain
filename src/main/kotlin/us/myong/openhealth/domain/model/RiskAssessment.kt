package us.myong.openhealth.domain.model

public typealias RiskAssessmentId = Id<RiskAssessment>

public class RiskAssessment(
    id: RiskAssessmentId = RiskAssessmentId(),
    public val patientId: PatientId,
    public val status: ObservationStatus,
    public val method: CodeableConcept? = null,
    public val effective: ClinicalTiming? = null,
    public val basis: ImmutableList<RecordLink<*>> = immutableListOf(),
    public val predictions: ImmutableList<Prediction> = immutableListOf(),
    public val mitigation: String? = null,
    public val encounterId: EncounterId? = null,
) : AggregateRoot<RiskAssessment>(id) {
    init {
        require(mitigation == null || mitigation.isNotBlank())
    }
}
