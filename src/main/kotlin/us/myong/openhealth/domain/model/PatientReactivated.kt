package us.myong.openhealth.domain.model

public data class PatientReactivated(
    override val aggregateId: PatientId,
    public val context: ActionContext,
) : DomainEvent<Patient>
