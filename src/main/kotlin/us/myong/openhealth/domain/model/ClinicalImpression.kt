package us.myong.openhealth.domain.model

public typealias ClinicalImpressionId = Id<ClinicalImpression>

public class ClinicalImpression(
    id: ClinicalImpressionId = ClinicalImpressionId(),
    public val patientId: PatientId,
    public val status: AssessmentStatus,
    public val encounterId: EncounterId? = null,
    public val effective: ClinicalTiming? = null,
    public val assessor: CareProvider? = null,
    public val problems: ImmutableList<ConditionId> = immutableListOf(),
    public val findings: ImmutableList<RecordLink<*>> = immutableListOf(),
    public val summary: String? = null,
    public val previous: ClinicalImpressionId? = null,
) : AggregateRoot<ClinicalImpression>(id) {
    init {
        require(summary == null || summary.isNotBlank())
        require(previous != id)
    }
}
