package us.myong.openhealth.domain.model

/** DICOM frame numbers are one-based. They are independent of series and instance numbers. */
public data class ImagingFrame(
    public val studyId: ImagingStudyId,
    public val series: DicomUid,
    public val instance: DicomUid,
    public val number: Int = 1,
) {
    init {
        require(number > 0)
    }
}
