package us.myong.openhealth.domain.model

public data class AIModel(
    public val provider: Code,
    public val name: String,
    public val version: String? = null,
) {
    init {
        require(name.isNotBlank() && (version == null || version.isNotBlank()))
    }
}
