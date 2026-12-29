package us.myong.openhealth.domain.model

public data class PackagedItem(
    public val type: CodeableConcept,
    public val quantity: Quantity,
    public val contents: MedicinalProductManufacturedId,
) {
    init {
        quantity.requirePositiveAmount()
    }
}
