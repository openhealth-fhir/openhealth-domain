package us.myong.openhealth.domain.model

public data class GroupMember(
    public val entity: RecordLink<*>,
    public val period: ClinicalPeriod? = null,
    public val inactive: Boolean? = null,
)
