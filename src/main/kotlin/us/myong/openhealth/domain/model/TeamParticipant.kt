package us.myong.openhealth.domain.model

public data class TeamParticipant(
    public val member: RecordLink<*>,
    public val roles: ImmutableList<CodeableConcept>,
    public val period: ClinicalPeriod? = null,
)
