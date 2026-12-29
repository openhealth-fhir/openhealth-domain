package us.myong.openhealth.domain.model

public data class OperationArgument(
    public val name: Code,
    public val input: Boolean,
    public val type: Code,
) {
    public val use: OperationParameterUse = if (input) OperationParameterUse.IN else OperationParameterUse.OUT
    public val parameterType: R4Type = requireNotNull(R4Type.from(type))
}
