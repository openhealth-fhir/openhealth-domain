package us.myong.openhealth.domain.model

import java.time.Instant

public data class AIProgress(
    public val phase: Code,
    public val completed: Int,
    public val total: Int,
    public val recordedAt: Instant,
) {
    init {
        require(total > 0 && completed in 0..total)
    }
}
