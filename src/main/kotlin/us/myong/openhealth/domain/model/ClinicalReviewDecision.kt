package us.myong.openhealth.domain.model

public data class ClinicalReviewDecision(
    public val status: ReviewStatus,
    public val reviewer: ActionContext,
    public val reason: CodeableConcept,
) {
    init {
        require(status != ReviewStatus.PENDING)
        reviewer.requireHuman()
    }
}
