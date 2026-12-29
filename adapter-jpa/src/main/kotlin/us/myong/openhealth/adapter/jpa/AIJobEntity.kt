package us.myong.openhealth.adapter.jpa

import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Index
import jakarta.persistence.Table
import us.myong.openhealth.domain.model.AIJobStatus
import java.time.Instant

@Entity
@Table(
    name = "oh_ai_job",
    indexes = [
        Index(name = "oh_ai_job_due", columnList = "status,priority,createdAt"),
        Index(name = "oh_ai_job_history", columnList = "patientId,createdAt,createdNanos,id"),
    ],
)
public open class AIJobEntity internal constructor(
    id: String,
) : AggregateEntity(id) {
    protected constructor() : this("")

    internal lateinit var patientId: String
    internal lateinit var analysisType: String
    internal lateinit var provider: String
    internal lateinit var modelName: String
    internal var modelVersion: String? = null
    internal lateinit var inputSource: String
    internal lateinit var inputKey: String
    internal var promptId: String? = null
    internal var promptRevision: Long? = null
    internal lateinit var createdAt: Instant
    internal var priority: Int = 5

    @field:Enumerated(EnumType.STRING)
    internal lateinit var status: AIJobStatus
    internal var scheduledAt: Instant? = null
    internal var startedAt: Instant? = null
    internal var completedAt: Instant? = null
    internal var resultId: String? = null
    internal var failureCode: String? = null
    internal var retryCount: Int = 0
    internal var cancellationReason: String? = null
    internal var phase: String? = null
    internal var progressCompleted: Int? = null
    internal var progressTotal: Int? = null
    internal var progressAt: Instant? = null

    // timestamp(6) stores whole microseconds. Null remainders preserve existing rows.
    internal var createdNanos: Int? = null
    internal var scheduledNanos: Int? = null
    internal var startedNanos: Int? = null
    internal var completedNanos: Int? = null
    internal var progressNanos: Int? = null
}
