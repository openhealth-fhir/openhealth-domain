package us.myong.openhealth.domain.model

public data class PatientRelationshipsChanged(
    override val aggregateId: RelatedPersonId,
    public val patientId: PatientId,
    public val context: ActionContext,
) : DomainEvent<RelatedPerson>
