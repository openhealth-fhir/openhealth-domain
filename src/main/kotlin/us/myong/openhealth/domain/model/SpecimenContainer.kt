package us.myong.openhealth.domain.model

public data class SpecimenContainer(
    public val type: CodeableConcept,
    public val minimumVolume: Quantity? = null,
    public val additive: CodeableConcept? = null,
    public val temperature: QuantityRange? = null,
) {
    init {
        minimumVolume?.requirePositiveAmount()
    }
}
