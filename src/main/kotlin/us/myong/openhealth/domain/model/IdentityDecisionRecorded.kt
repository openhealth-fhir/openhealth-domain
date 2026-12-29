package us.myong.openhealth.domain.model

public data class IdentityDecisionRecorded(
    override val aggregateId: IdentityReconciliationId,
    public val memberId: MemberId,
    public val decision: IdentityDecision,
) : DomainEvent<IdentityReconciliation>
