package us.myong.openhealth.domain.model

public data class ElementConstraint(
    public val path: String,
    public val minimum: Int,
    public val maximum: Int?,
    public val binding: Canonical? = null,
) {
    init {
        require(path.isNotBlank() && minimum >= 0 && (maximum == null || maximum >= minimum))
    }
}
