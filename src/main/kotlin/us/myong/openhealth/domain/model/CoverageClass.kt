package us.myong.openhealth.domain.model

public data class CoverageClass(
    public val type: CodeableConcept,
    public val value: String,
    public val name: String? = null,
) {
    init {
        require(value.isNotBlank() && (name == null || name.isNotBlank()))
    }
}
