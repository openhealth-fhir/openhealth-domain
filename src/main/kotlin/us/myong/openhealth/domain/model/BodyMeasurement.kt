package us.myong.openhealth.domain.model

import java.math.BigDecimal

public data class BodyMeasurement(
    public val metric: BodyMetric,
    public val value: BigDecimal,
    public val region: BodyRegion? = null,
) {
    init {
        require(region == null || metric == BodyMetric.SKELETAL_MUSCLE || metric == BodyMetric.FAT_MASS)
        require(value.signum() >= 0)
        if (metric == BodyMetric.FAT_PERCENT) require(value <= BigDecimal("100"))
        if (metric == BodyMetric.EXTRACELLULAR_WATER_RATIO) require(value <= BigDecimal.ONE)
    }

    public val quantity: Quantity
        get() = Quantity(value, metric.clinicalUnit.measurement)
}
