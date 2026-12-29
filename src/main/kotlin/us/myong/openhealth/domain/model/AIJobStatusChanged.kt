package us.myong.openhealth.domain.model

import java.time.Instant

public data class AIJobStatusChanged(
    override val aggregateId: AIAnalysisJobId,
    public val patientId: PatientId,
    public val execution: AIExecution,
    public val occurredAt: Instant,
    public val previous: AIExecution? = null,
) : DomainEvent<AIAnalysisJob>
