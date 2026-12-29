package us.myong.openhealth.domain.model

import java.time.Instant

/** Validation is shared by new jobs, lifecycle transitions and rehydration. */
public data class AIExecution(
    public val status: AIJobStatus = AIJobStatus.PENDING,
    public val scheduledAt: Instant? = null,
    public val startedAt: Instant? = null,
    public val completedAt: Instant? = null,
    public val resultId: AIAnalysisArtifactId? = null,
    public val error: Code? = null,
    public val retryCount: Int = 0,
    public val progress: AIProgress? = null,
    public val cancellationReason: Code? = null,
) {
    init {
        require(retryCount >= 0)
        if (status == AIJobStatus.FAILED) require(retryCount > 0)
        if (status != AIJobStatus.CANCELLED) require((startedAt == null) == (status == AIJobStatus.PENDING))
        require((completedAt == null) == (status == AIJobStatus.PENDING || status == AIJobStatus.PROCESSING))
        require((cancellationReason != null) == (status == AIJobStatus.CANCELLED))
        require((resultId != null) == (status == AIJobStatus.COMPLETED))
        require((error != null) == (status == AIJobStatus.FAILED))
        require(startedAt == null || scheduledAt == null || startedAt >= scheduledAt)
        require(completedAt == null || startedAt == null || completedAt >= startedAt)
        require(progress == null || (startedAt != null && progress.recordedAt >= startedAt))
        require(progress == null || completedAt == null || completedAt >= progress.recordedAt)
    }
}
