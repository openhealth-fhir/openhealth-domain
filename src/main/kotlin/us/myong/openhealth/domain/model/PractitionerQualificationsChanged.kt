package us.myong.openhealth.domain.model

public data class PractitionerQualificationsChanged(
    override val aggregateId: PractitionerId,
    public val context: ActionContext,
) : DomainEvent<Practitioner>
