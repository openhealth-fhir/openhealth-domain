package us.myong.openhealth.domain.model

public typealias VerificationResultId = Id<VerificationResult>

public class VerificationResult(
    id: VerificationResultId = VerificationResultId(),
    public val targets: ImmutableList<RecordLink<*>>,
    public val status: VerificationStatus,
    public val statusDate: ClinicalTime? = null,
    public val validatedBy: OrganizationId? = null,
    public val lastPerformed: ClinicalTime? = null,
    public val nextScheduled: ClinicalDate? = null,
    public val sources: ImmutableList<Identifier> = immutableListOf(),
) : AggregateRoot<VerificationResult>(id) {
    init {
        require(targets.isNotEmpty())
    }
}
