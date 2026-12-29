package us.myong.openhealth.domain.model

public data class FoodPortion(
    public val food: CodeableConcept,
    public val amount: Quantity,
    public val allergens: ImmutableList<CodeableConcept> = immutableListOf(),
) {
    init {
        amount.requirePositiveAmount()
        require(amount.unit != null)
    }
}
