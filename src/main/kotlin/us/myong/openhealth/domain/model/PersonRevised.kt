package us.myong.openhealth.domain.model

public data class PersonRevised(
    override val aggregateId: PersonId,
    public val version: Long,
    public val change: PersonChange,
    public val edit: PersonEdit,
    public val fields: ImmutableList<PersonField> = immutableListOf(),
    public val target: RecordLink<*>? = null,
) : DomainEvent<Person> {
    init {
        require(version > 1 && edit.expectedVersion == version - 1)
        require((change == PersonChange.DETAILS_UPDATED) == fields.isNotEmpty())
        require(fields.distinct().size == fields.size)
        val linkChanges = setOf(PersonChange.ROLE_LINKED, PersonChange.ROLE_UNLINKED, PersonChange.ASSURANCE_CHANGED)
        require((change in linkChanges) == (target != null))
        if (target != null) {
            target.requirePersonTarget()
            require(target != RecordLink(Person::class, aggregateId))
        }
    }
}
