package us.myong.openhealth.domain.model

import java.time.Instant

/** A trusted persistence snapshot. Public commands must use the profile's transitions. */
public data class PersonalProfileState(
    public val id: PersonalProfileId,
    public val details: ProfileDetails,
    public val patientId: PatientId?,
    public val active: Boolean,
    public val activation: Long,
    public val changedAt: Instant?,
    public val connections: ImmutableList<ConnectionRegistration>,
) {
    init {
        require(activation > 0 && (active || activation > 1))
        require(changedAt != null || (patientId == null && activation == 1L))
        require(patientId != null || connections.isEmpty())
        require(connections.distinctBy { it.connectionId }.size == connections.size)
        require(connections.distinctBy { it.provider }.size == connections.size)
    }
}
