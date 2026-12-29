package us.myong.openhealth.domain.model

import java.math.BigDecimal

public data class Frequency(
    public val occurrences: Int,
    public val period: BigDecimal,
    public val unit: TimeUnit,
) {
    init {
        require(occurrences > 0 && period.signum() > 0)
    }
}
