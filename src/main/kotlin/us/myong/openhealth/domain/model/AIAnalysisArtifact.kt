package us.myong.openhealth.domain.model

import java.time.Instant

public typealias AIAnalysisArtifactId = Id<AIAnalysisArtifact>

/** Content is stored externally. Evidence retains the record version used by the analysis. */
public class AIAnalysisArtifact(
    id: AIAnalysisArtifactId = AIAnalysisArtifactId(),
    public val patientId: PatientId,
    public val jobId: AIAnalysisJobId,
    public val model: AIModel,
    public val createdAt: Instant,
    public val content: Identifier,
    public val evidence: ImmutableList<AnalysisEvidence>,
    public val attempt: AIAnalysisAttempt = AIAnalysisAttempt(jobId),
    public val imagingOutput: ImagingOutput? = null,
) : AggregateRoot<AIAnalysisArtifact>(id) {
    init {
        require(attempt.jobId == jobId)
        evidence.requireEvidenceFor(patientId)
        if (imagingOutput != null) {
            val study = RecordLink(ImagingStudy::class, imagingOutput.studyId)
            require(evidence.any { it.source.record == study })
        }
    }
}

internal fun List<AnalysisEvidence>.requireEvidenceFor(patientId: PatientId) {
    require(isNotEmpty() && all { it.patientId == patientId })
    require(distinct().size == size)
    require(map { it.source }.distinct().size == distinctBy { it.source.record }.size) {
        "Conflicting versions of a source record"
    }
}
