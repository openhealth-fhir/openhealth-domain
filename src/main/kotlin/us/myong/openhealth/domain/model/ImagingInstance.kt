package us.myong.openhealth.domain.model

public data class ImagingInstance(
    public val uid: DicomUid,
    public val sopClass: Coding,
    public val number: Int? = null,
    public val frames: Int? = null,
) {
    init {
        require(number == null || number >= 0)
        require(frames == null || frames > 0)
    }
}
