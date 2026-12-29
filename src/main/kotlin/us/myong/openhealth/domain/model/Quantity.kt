package us.myong.openhealth.domain.model

import java.math.BigDecimal

public data class Quantity(
    public val value: BigDecimal,
    public val unit: MeasurementUnit? = null,
    public val comparator: QuantityComparator? = null,
) {
    internal fun requirePositiveAmount() {
        require(value.signum() > 0 && comparator == null) { "Expected a positive, exact amount" }
    }
}
