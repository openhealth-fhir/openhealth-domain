package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.AIAnalysisJob
import java.time.Instant

public interface AIAnalysisRepository : AggregateRepository<AIAnalysisJob> {
    /** Atomically select and transition one due job in priority, creation time and ID order. */
    public fun claimNext(at: Instant): Versioned<AIAnalysisJob>?
}
