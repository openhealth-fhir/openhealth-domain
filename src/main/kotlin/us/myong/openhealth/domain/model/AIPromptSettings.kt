package us.myong.openhealth.domain.model

import java.math.BigDecimal

public data class AIPromptSettings(
    public val model: AIModel,
    public val maximumTokens: Int,
    public val temperature: BigDecimal,
    public val variables: ImmutableList<Code> = immutableListOf(),
) {
    init {
        require(maximumTokens > 0 && temperature.signum() >= 0)
        require(variables.distinct().size == variables.size)
    }
}
