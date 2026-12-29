package us.myong.openhealth.domain.model

public data class ReferenceRange(
    public val bounds: QuantityRange? = null,
    public val text: String? = null,
    public val type: CodeableConcept? = null,
    public val appliesTo: ImmutableList<CodeableConcept> = immutableListOf(),
    public val age: QuantityRange? = null,
) {
    init {
        require(text == null || text.isNotBlank())
        require(bounds != null || text != null)
    }
}
