package us.myong.openhealth.domain.model

import java.math.BigDecimal

public data class SegmentedRegion(
    public val structure: Coding,
    public val volumeMl: BigDecimal,
    public val side: BodyLaterality? = null,
) {
    init {
        require(structure.system != null && volumeMl.signum() >= 0)
    }
}
