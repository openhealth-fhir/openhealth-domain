package us.myong.openhealth.domain.model

/** Job IDs are stable across retries. The first claimed attempt has index zero. */
public data class AIAnalysisAttempt(
    public val jobId: AIAnalysisJobId,
    public val index: Int = 0,
) {
    init {
        require(index >= 0)
    }
}
