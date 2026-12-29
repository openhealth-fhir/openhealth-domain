package us.myong.openhealth.domain.model

public typealias OperationDefinitionId = Id<OperationDefinition>

public class OperationDefinition(
    id: OperationDefinitionId = OperationDefinitionId(),
    public val publication: Publication,
    public val kind: OperationKind,
    public val code: Code,
    public val system: Boolean,
    public val type: Boolean,
    public val instance: Boolean,
    public val resources: ImmutableList<Code> = immutableListOf(),
    public val parameters: ImmutableList<OperationArgument> = immutableListOf(),
) : AggregateRoot<OperationDefinition>(id) {
    public val resourceTypes: ImmutableList<R4ResourceType> = resources.resourceTypes()

    init {
        require(system || type || instance)
    }
}
