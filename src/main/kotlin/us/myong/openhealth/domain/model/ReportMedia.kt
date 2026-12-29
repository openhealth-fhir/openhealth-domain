package us.myong.openhealth.domain.model

public data class ReportMedia(
    public val mediaId: MediaId,
    public val comment: String? = null,
    public val segment: MediaSegment? = null,
    public val annotation: ImageAnnotation? = null,
) {
    init {
        require(comment == null || comment.isNotBlank())
    }
}
