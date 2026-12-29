package us.myong.openhealth.domain.model

import java.math.BigDecimal

/** R4 keeps errors and out-of-range readings distinct from numeric zero. */
public sealed interface SampleValue {
    public data class Reading(
        public val value: BigDecimal,
    ) : SampleValue

    public data object Error : SampleValue

    public data object BelowLimit : SampleValue

    public data object AboveLimit : SampleValue
}
