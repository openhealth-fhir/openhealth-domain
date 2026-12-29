package us.myong.openhealth.domain.model

import java.time.Duration

public data class MediaSegment(
    public val start: Duration,
    public val end: Duration,
) {
    init {
        require(!start.isNegative && end > start)
    }
}
