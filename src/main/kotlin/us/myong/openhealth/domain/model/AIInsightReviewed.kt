package us.myong.openhealth.domain.model

public data class AIInsightReviewed(
    override val aggregateId: AIInsightReportId,
    public val decision: ClinicalReviewDecision,
    public val correction: Identifier?,
) : DomainEvent<AIInsightReport> {
    init {
        require(correction == null || decision.status == ReviewStatus.ACCEPTED)
    }
}
