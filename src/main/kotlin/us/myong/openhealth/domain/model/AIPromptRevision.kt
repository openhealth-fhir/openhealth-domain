package us.myong.openhealth.domain.model

public data class AIPromptRevision(
    public val promptId: AIPromptId,
    public val version: Long,
) {
    init {
        require(version > 0)
    }
}
