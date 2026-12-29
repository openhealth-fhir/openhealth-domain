package us.myong.openhealth.domain.model

public data class ClaimLine(
    public val sequence: Int,
    public val service: CodeableConcept,
    public val serviced: ClinicalTiming? = null,
    public val encounter: EncounterId? = null,
    public val quantity: Quantity? = null,
    public val unitPrice: Money? = null,
    public val net: Money? = null,
) {
    init {
        require(sequence > 0)
        quantity?.requirePositiveAmount()
        require(unitPrice == null || net == null || unitPrice.currency == net.currency)
    }
}
