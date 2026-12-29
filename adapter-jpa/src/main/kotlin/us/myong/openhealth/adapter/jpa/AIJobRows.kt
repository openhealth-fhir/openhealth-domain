package us.myong.openhealth.adapter.jpa

import jakarta.persistence.LockModeType
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.Lock
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import us.myong.openhealth.domain.model.AIJobStatus
import java.time.Instant
import java.time.temporal.ChronoUnit

public interface AIJobRows : JpaAggregateRepository<AIJobEntity> {
    @Query(
        value =
            "select j from AIJobEntity j where j.patientId = :patientId " +
                "order by j.createdAt desc, coalesce(j.createdNanos, 0) desc, j.id asc",
        countQuery = "select count(j) from AIJobEntity j where j.patientId = :patientId",
    )
    public fun history(
        @Param("patientId") patientId: String,
        pageable: Pageable,
    ): Page<AIJobEntity>

    public fun due(
        status: AIJobStatus,
        at: Instant,
        pageable: Pageable,
    ): List<AIJobEntity> = dueAtPrecision(status, at.truncatedTo(ChronoUnit.MICROS), at.nano % 1_000, pageable)

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(
        "select j from AIJobEntity j where j.status = :status " +
            "and (j.createdAt < :at or (j.createdAt = :at and coalesce(j.createdNanos, 0) <= :nanos)) " +
            "and (j.scheduledAt is null or j.scheduledAt < :at " +
            "or (j.scheduledAt = :at and coalesce(j.scheduledNanos, 0) <= :nanos)) " +
            "order by j.priority desc, j.createdAt asc, coalesce(j.createdNanos, 0) asc, j.id asc",
    )
    public fun dueAtPrecision(
        @Param("status") status: AIJobStatus,
        @Param("at") at: Instant,
        @Param("nanos") nanos: Int,
        pageable: Pageable,
    ): List<AIJobEntity>
}
