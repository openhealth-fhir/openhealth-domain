package us.myong.openhealth.domain.model

public data class PaymentAllocation(
    public val type: CodeableConcept,
    public val amount: Money,
    public val request: RecordLink<*>? = null,
    public val payee: CareProvider? = null,
)
