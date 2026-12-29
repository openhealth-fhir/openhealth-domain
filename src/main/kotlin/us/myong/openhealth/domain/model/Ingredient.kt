package us.myong.openhealth.domain.model

public data class Ingredient(
    public val substance: CodeableConcept,
    public val active: Boolean? = null,
    public val strength: Ratio? = null,
) {
    init {
        strength?.numerator?.requirePositiveAmount()
        strength?.denominator?.requirePositiveAmount()
    }
}
