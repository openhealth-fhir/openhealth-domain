package us.myong.openhealth.domain.model

import java.time.Instant

/** Messages use content references so transcripts and attached records stay under adapter access controls. */
public data class AIMessage(
    public val id: Id<AIMessage>,
    public val role: AIMessageRole,
    public val content: Identifier,
    public val createdAt: Instant,
    public val usage: TokenUsage? = null,
    public val toolCalls: ImmutableList<Identifier> = immutableListOf(),
    public val respondsTo: Identifier? = null,
) {
    init {
        require((role == AIMessageRole.TOOL) == (respondsTo != null))
        require(toolCalls.isEmpty() || role == AIMessageRole.ASSISTANT)
        require(toolCalls.distinct().size == toolCalls.size)
    }
}
