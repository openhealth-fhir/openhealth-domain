package us.myong.openhealth.domain.model

public typealias CodeSystemId = Id<CodeSystem>

public class CodeSystem(
    id: CodeSystemId = CodeSystemId(),
    public val publication: Publication,
    public val content: CodeContent,
    public val caseSensitive: Boolean,
    public val concepts: ImmutableList<DefinedConcept> = immutableListOf(),
    public val valueSet: Canonical? = null,
    public val supplements: Canonical? = null,
    public val hierarchyMeaning: HierarchyMeaning? = null,
) : AggregateRoot<CodeSystem>(id) {
    init {
        require((content == CodeContent.SUPPLEMENT) == (supplements != null))
        require(content != CodeContent.NOT_PRESENT || concepts.isEmpty())
        require(concepts.distinctBy { key(it.code) }.size == concepts.size)
    }

    private fun key(code: Code): String = if (caseSensitive) code.value else code.value.lowercase()

    public fun find(code: Code): DefinedConcept? = concepts.firstOrNull { key(it.code) == key(code) }
}
