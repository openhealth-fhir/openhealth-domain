package us.myong.openhealth.domain.model

public data class DefinedConcept(
    public val code: Code,
    public val display: String? = null,
    public val definition: String? = null,
    public val deprecated: Boolean = false,
) {
    init {
        require(display == null || display.isNotBlank())
        require(definition == null || definition.isNotBlank())
    }
}
