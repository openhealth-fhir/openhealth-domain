package us.myong.openhealth.domain.model

public data class OperationParameter(
    public val name: Code,
    public val value: ParameterValue,
)
