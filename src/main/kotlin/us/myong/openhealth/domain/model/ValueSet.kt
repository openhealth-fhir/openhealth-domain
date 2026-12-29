package us.myong.openhealth.domain.model

public typealias ValueSetId = Id<ValueSet>

public class ValueSet(
    id: ValueSetId = ValueSetId(),
    public val publication: Publication,
    public val includes: ImmutableList<CodeSelection>,
    public val excludes: ImmutableList<CodeSelection> = immutableListOf(),
    public val immutable: Boolean? = null,
) : AggregateRoot<ValueSet>(id) {
    init {
        require(includes.isNotEmpty())
    }

    public fun contains(coding: Coding): Boolean =
        includes.any { it.matches(coding) } && excludes.none { it.matches(coding) }
}
