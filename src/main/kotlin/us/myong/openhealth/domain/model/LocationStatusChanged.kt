package us.myong.openhealth.domain.model

public data class LocationStatusChanged(
    override val aggregateId: LocationId,
    public val status: LocationStatus,
    public val context: ActionContext,
) : DomainEvent<Location>
