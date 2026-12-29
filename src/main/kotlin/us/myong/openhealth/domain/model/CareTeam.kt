package us.myong.openhealth.domain.model

public typealias CareTeamId = Id<CareTeam>

public class CareTeam(
    id: CareTeamId = CareTeamId(),
    public val patientId: PatientId,
    public val name: String? = null,
    public val status: CareTeamStatus? = null,
    public val period: ClinicalPeriod? = null,
    public val participants: ImmutableList<TeamParticipant> = immutableListOf(),
    public val encounterId: EncounterId? = null,
    public val reasons: ImmutableList<ConditionId> = immutableListOf(),
    public val organizations: ImmutableList<OrganizationId> = immutableListOf(),
) : AggregateRoot<CareTeam>(id) {
    init {
        require(name == null || name.isNotBlank())
    }
}
