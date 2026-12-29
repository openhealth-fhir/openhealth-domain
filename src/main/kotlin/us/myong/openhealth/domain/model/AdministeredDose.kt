package us.myong.openhealth.domain.model

public data class AdministeredDose(
    public val amount: Quantity? = null,
    public val rate: Ratio? = null,
    public val description: String? = null,
    public val route: CodeableConcept? = null,
    public val site: CodeableConcept? = null,
    public val method: CodeableConcept? = null,
) {
    init {
        require(description == null || description.isNotBlank())
        require(amount != null || rate != null || description != null)
        amount?.requirePositiveAmount()
        rate?.numerator?.requirePositiveAmount()
        rate?.denominator?.requirePositiveAmount()
    }
}
