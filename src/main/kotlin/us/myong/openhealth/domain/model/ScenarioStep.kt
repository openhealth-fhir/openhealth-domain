package us.myong.openhealth.domain.model

public data class ScenarioStep(
    public val operation: Code,
    public val initiator: Code,
    public val receiver: Code,
)
