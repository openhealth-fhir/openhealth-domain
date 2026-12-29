package us.myong.openhealth.domain.model

public typealias PaymentReconciliationId = Id<PaymentReconciliation>

public class PaymentReconciliation(
    id: PaymentReconciliationId = PaymentReconciliationId(),
    public val status: FinancialStatus,
    public val created: ClinicalTime,
    public val paymentDate: ClinicalDate,
    public val paymentAmount: Money,
    public val issuer: OrganizationId? = null,
    public val period: ClinicalPeriod? = null,
    public val outcome: ProcessingOutcome? = null,
    public val allocations: ImmutableList<PaymentAllocation> = immutableListOf(),
) : AggregateRoot<PaymentReconciliation>(id) {
    init {
        require(allocations.all { it.amount.currency == paymentAmount.currency })
    }
}
