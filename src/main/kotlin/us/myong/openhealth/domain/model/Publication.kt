package us.myong.openhealth.domain.model

public data class Publication(
    public val canonical: Canonical,
    public val name: String,
    public val status: PublicationStatus,
    public val publisher: String? = null,
    public val date: ClinicalTime? = null,
    public val experimental: Boolean? = null,
) {
    init {
        require(name.isNotBlank() && (publisher == null || publisher.isNotBlank()))
    }
}
