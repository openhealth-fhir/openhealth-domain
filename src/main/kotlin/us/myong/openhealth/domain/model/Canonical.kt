package us.myong.openhealth.domain.model

public data class Canonical(
    public val uri: Namespace,
    public val version: String? = null,
) {
    init {
        require(version == null || version.isNotBlank())
    }
}
