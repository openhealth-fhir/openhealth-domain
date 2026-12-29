package us.myong.openhealth.domain.model

public data class PatientCareTeamChanged(
    override val aggregateId: PatientId,
    public val context: ActionContext,
) : DomainEvent<Patient>
