package us.myong.openhealth.domain.model

public data class DirectoryActivityChanged<A : AggregateRoot<A>>(
    override val aggregateId: Id<A>,
    public val active: Boolean,
    public val context: ActionContext,
) : DomainEvent<A>
