package us.myong.openhealth.domain.model

public data class BundleEntry(
    public val resource: RecordLink<*>,
    public val fullUrl: Namespace? = null,
    public val version: String? = null,
) {
    init {
        require(version == null || version.isNotBlank())
        require(fullUrl == null || "/_history/" !in fullUrl.value) { "Use a version-independent entry URL" }
    }
}
