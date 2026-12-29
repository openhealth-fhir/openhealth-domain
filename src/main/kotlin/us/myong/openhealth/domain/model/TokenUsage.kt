package us.myong.openhealth.domain.model

public data class TokenUsage(
    public val input: Long,
    public val output: Long,
) {
    init {
        require(input >= 0 && output >= 0)
        Math.addExact(input, output)
    }

    public val total: Long get() = input + output
}
