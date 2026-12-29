package us.myong.openhealth.domain.model

public data class InvoiceLine(
    public val chargeId: ChargeItemId,
    public val net: Money,
    public val tax: Money? = null,
) {
    init {
        require(tax == null || tax.currency == net.currency)
    }

    public val gross: Money get() = tax?.let { net + it } ?: net
}
