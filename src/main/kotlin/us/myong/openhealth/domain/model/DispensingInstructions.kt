package us.myong.openhealth.domain.model

public data class DispensingInstructions(
    public val quantity: Quantity,
    public val repeats: Int? = null,
    public val validity: ClinicalPeriod? = null,
    public val dispenser: OrganizationId? = null,
) {
    init {
        quantity.requirePositiveAmount()
        require(repeats == null || repeats >= 0)
    }
}
