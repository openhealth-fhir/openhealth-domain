package us.myong.openhealth.domain.model

public data class Attachment(
    public val mediaType: Code,
    public val binaryId: BinaryId? = null,
    public val location: Namespace? = null,
    public val title: String? = null,
    public val created: ClinicalTime? = null,
    public val sizeBytes: Long? = null,
) {
    init {
        require(binaryId != null || location != null)
        require(mediaType.isMediaType())
        require(title == null || title.isNotBlank())
        require(sizeBytes == null || sizeBytes >= 0)
    }
}
