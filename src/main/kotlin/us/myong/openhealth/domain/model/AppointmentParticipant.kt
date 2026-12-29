package us.myong.openhealth.domain.model

public data class AppointmentParticipant(
    public val actor: RecordLink<*>,
    public val status: ParticipationStatus,
    public val roles: ImmutableList<CodeableConcept> = immutableListOf(),
    public val required: Boolean? = null,
    public val informationOnly: Boolean = false,
) {
    init {
        actor.requireAppointmentActor()
        require(!informationOnly || required == null)
    }

    public constructor(
        actor: RecordLink<*>,
        status: ParticipationStatus,
        requirement: ParticipantRequirement,
        roles: ImmutableList<CodeableConcept> = immutableListOf(),
    ) : this(
        actor,
        status,
        roles,
        when (requirement) {
            ParticipantRequirement.REQUIRED -> true
            ParticipantRequirement.OPTIONAL -> false
            ParticipantRequirement.INFORMATION_ONLY -> null
        },
        requirement == ParticipantRequirement.INFORMATION_ONLY,
    )

    public val requirement: ParticipantRequirement?
        get() =
            when {
                informationOnly -> ParticipantRequirement.INFORMATION_ONLY
                required == true -> ParticipantRequirement.REQUIRED
                required == false -> ParticipantRequirement.OPTIONAL
                else -> null
            }
}
