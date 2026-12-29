package us.myong.openhealth.domain.model

public data class AvailabilityChanged<A : AggregateRoot<A>>(
    override val aggregateId: Id<A>,
    public val context: ActionContext,
) : DomainEvent<A>
