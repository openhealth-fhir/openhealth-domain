package us.myong.openhealth.domain.model

public data class ImagingStudyStatusChanged(
    override val aggregateId: ImagingStudyId,
    public val previous: ImagingStudyStatus,
    public val status: ImagingStudyStatus,
    public val context: ActionContext,
) : DomainEvent<ImagingStudy>
