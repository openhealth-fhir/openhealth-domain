package us.myong.openhealth.domain.model

public typealias ParametersId = Id<Parameters>

public class Parameters(
    id: ParametersId = ParametersId(),
    public val parameters: ImmutableList<OperationParameter> = immutableListOf(),
) : AggregateRoot<Parameters>(id)
