package us.myong.openhealth.domain.model

import java.time.Instant

/** A provider receives the input and attempt identity without control over the job lifecycle. */
public class AIAnalysisRequest internal constructor(
    public val jobId: AIAnalysisJobId,
    public val analysisType: Code,
    public val input: AIInputReference,
    public val model: AIModel,
    public val prompt: AIPromptRevision?,
    public val startedAt: Instant,
    public val retryCount: Int,
) {
    public val attempt: AIAnalysisAttempt = AIAnalysisAttempt(jobId, retryCount)

    public fun result(
        id: AIAnalysisArtifactId = AIAnalysisArtifactId(),
        createdAt: Instant,
        content: Identifier,
        evidence: ImmutableList<AnalysisEvidence>,
        imagingOutput: ImagingOutput? = null,
    ): AIAnalysisArtifact {
        require(createdAt >= startedAt)
        return AIAnalysisArtifact(
            id,
            input.patientId,
            jobId,
            model,
            createdAt,
            content,
            evidence,
            attempt,
            imagingOutput,
        )
    }
}
