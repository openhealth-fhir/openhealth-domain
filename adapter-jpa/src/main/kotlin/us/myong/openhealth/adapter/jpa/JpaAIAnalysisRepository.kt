package us.myong.openhealth.adapter.jpa

import org.springframework.data.domain.Pageable
import org.springframework.transaction.PlatformTransactionManager
import org.springframework.transaction.support.TransactionTemplate
import us.myong.openhealth.domain.model.AIAnalysisJob
import us.myong.openhealth.domain.model.AIAnalysisJobId
import us.myong.openhealth.domain.model.AIJobStatus
import us.myong.openhealth.domain.model.PatientId
import us.myong.openhealth.domain.port.AIAnalysisRepository
import us.myong.openhealth.domain.port.AIJobHistory
import us.myong.openhealth.domain.port.EventOutbox
import us.myong.openhealth.domain.port.PageRequest
import us.myong.openhealth.domain.port.PageResult
import us.myong.openhealth.domain.port.Versioned
import java.time.Instant

public class JpaAIAnalysisRepository(
    private val rows: AIJobRows,
    outbox: EventOutbox<AIAnalysisJob>,
    manager: PlatformTransactionManager,
) : AIAnalysisRepository,
    AIJobHistory {
    private val store = SpringDataAggregateAdapter(rows, AIJobMapper, outbox, manager)
    private val transactions = TransactionTemplate(manager)

    override fun find(id: AIAnalysisJobId): Versioned<AIAnalysisJob>? = store.find(id)

    override fun forPatient(
        patientId: PatientId,
        request: PageRequest,
    ): PageResult<Versioned<AIAnalysisJob>> = store.findPage(request) { rows.history(patientId.value, it) }

    override fun insert(aggregate: AIAnalysisJob): Versioned<AIAnalysisJob> = store.insert(aggregate)

    override fun update(snapshot: Versioned<AIAnalysisJob>): Versioned<AIAnalysisJob> = store.update(snapshot)

    override fun claimNext(at: Instant): Versioned<AIAnalysisJob>? =
        transactions.execute {
            val row = rows.due(AIJobStatus.PENDING, at, Pageable.ofSize(1)).firstOrNull() ?: return@execute null
            val snapshot = store.restore(row)
            snapshot.aggregate.claim(at)
            store.update(snapshot)
        }
}
