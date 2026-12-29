package us.myong.openhealth.domain.model

public data class PersonDetailsApplied<A : AggregateRoot<A>>(
    override val aggregateId: Id<A>,
    public val source: RecordVersion,
    public val fields: ImmutableList<PersonField>,
    public val context: ActionContext,
    public val reason: Code,
) : DomainEvent<A> {
    init {
        require(source.record.type == Person::class)
        require(fields.isNotEmpty() && fields.distinct().size == fields.size)
        context.requireHuman()
    }
}
