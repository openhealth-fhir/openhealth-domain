package us.myong.openhealth.domain.model

public data class Adjudication(
    public val category: CodeableConcept,
    public val amount: Money,
    public val reason: CodeableConcept? = null,
    public val itemSequence: Int? = null,
) {
    init {
        require(itemSequence == null || itemSequence > 0)
    }
}
