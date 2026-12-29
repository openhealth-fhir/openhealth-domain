package us.myong.openhealth.domain.model

import java.time.Instant

public typealias AIAnalysisJobId = Id<AIAnalysisJob>

public class AIAnalysisJob(
    id: AIAnalysisJobId = AIAnalysisJobId(),
    public val patientId: PatientId,
    public val analysisType: Code,
    public val model: AIModel,
    public val input: AIInputReference,
    public val createdAt: Instant,
    public val priority: Int = 5,
    public val prompt: AIPromptRevision? = null,
    execution: AIExecution = AIExecution(),
) : AggregateRoot<AIAnalysisJob>(id) {
    init {
        require(input.patientId == patientId)
        require(execution.startedAt == null || execution.startedAt >= createdAt)
        require(execution.completedAt == null || execution.completedAt >= createdAt)
    }

    public var execution: AIExecution = execution
        private set

    public val kind: AnalysisKind? get() = AnalysisKind.from(analysisType)

    public fun eligible(at: Instant): Boolean =
        execution.status == AIJobStatus.PENDING && createdAt <= at && execution.scheduledAt?.isAfter(at) != true

    public fun claim(at: Instant) {
        check(eligible(at))
        transition(execution.copy(status = AIJobStatus.PROCESSING, startedAt = at), at)
    }

    public fun request(): AIAnalysisRequest {
        check(execution.status == AIJobStatus.PROCESSING)
        return AIAnalysisRequest(
            id,
            analysisType,
            input,
            model,
            prompt,
            checkNotNull(execution.startedAt),
            execution.retryCount,
        )
    }

    public fun fail(
        error: Code,
        at: Instant,
    ): Unit = fail(AIAnalysisAttempt(id), error, at)

    private fun requireRunning(attempt: AIAnalysisAttempt) {
        check(execution.status == AIJobStatus.PROCESSING)
        require(attempt == AIAnalysisAttempt(id, execution.retryCount)) { "Stale analysis attempt" }
    }

    public fun reportProgress(
        attempt: AIAnalysisAttempt,
        progress: AIProgress,
    ) {
        requireRunning(attempt)
        execution.progress?.let { previous ->
            require(progress.recordedAt >= previous.recordedAt)
            if (progress.phase == previous.phase) {
                require(progress.total == previous.total && progress.completed >= previous.completed)
            }
        }
        if (progress != execution.progress) transition(execution.copy(progress = progress), progress.recordedAt)
    }

    public fun cancel(
        reason: Code,
        at: Instant,
    ) {
        check(execution.status == AIJobStatus.PENDING || execution.status == AIJobStatus.PROCESSING)
        require(at >= createdAt)
        transition(
            execution.copy(status = AIJobStatus.CANCELLED, completedAt = at, cancellationReason = reason),
            at,
        )
    }

    public fun fail(
        attempt: AIAnalysisAttempt,
        error: Code,
        at: Instant,
    ) {
        requireRunning(attempt)
        transition(
            execution.copy(
                status = AIJobStatus.FAILED,
                completedAt = at,
                error = error,
                retryCount = Math.incrementExact(execution.retryCount),
            ),
            at,
        )
    }

    public fun retry(
        at: Instant,
        scheduledAt: Instant = at,
    ) {
        check(execution.status == AIJobStatus.FAILED)
        require(at >= checkNotNull(execution.completedAt) && scheduledAt >= at)
        transition(AIExecution(scheduledAt = scheduledAt, retryCount = execution.retryCount), at)
    }

    public fun complete(
        artifact: AIAnalysisArtifact,
        at: Instant,
    ) {
        requireRunning(artifact.attempt)
        require(artifact.patientId == patientId && artifact.model == model)
        require(artifact.createdAt in checkNotNull(execution.startedAt)..at)
        when (kind) {
            AnalysisKind.IMAGING,
            AnalysisKind.MESH_GENERATION,
            AnalysisKind.SEGMENTATION,
            AnalysisKind.MUSCLE_SEGMENTATION,
            AnalysisKind.LUNG_ANALYSIS,
            AnalysisKind.LIVER_ANALYSIS,
            -> require(artifact.evidence.any { it.source.record.type in setOf(ImagingStudy::class, Media::class) })
            else -> Unit
        }
        when (artifact.imagingOutput) {
            is ImagingOutput.Mesh -> require(kind == AnalysisKind.MESH_GENERATION)
            is ImagingOutput.Segmentation ->
                require(
                    kind == AnalysisKind.SEGMENTATION ||
                        kind == AnalysisKind.MUSCLE_SEGMENTATION ||
                        kind == AnalysisKind.LUNG_ANALYSIS ||
                        kind == AnalysisKind.LIVER_ANALYSIS,
                )
            null -> Unit
        }
        transition(execution.copy(status = AIJobStatus.COMPLETED, completedAt = at, resultId = artifact.id), at)
    }

    private fun transition(
        next: AIExecution,
        at: Instant,
    ) {
        val previous = execution
        execution = next
        record(AIJobStatusChanged(id, patientId, next, at, previous))
    }
}
