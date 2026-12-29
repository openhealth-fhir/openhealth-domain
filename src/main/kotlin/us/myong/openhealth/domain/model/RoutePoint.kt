package us.myong.openhealth.domain.model

import java.math.BigDecimal
import java.time.OffsetDateTime

public data class RoutePoint(
    public val measuredAt: OffsetDateTime,
    public val latitude: BigDecimal,
    public val longitude: BigDecimal,
    public val elevationMetres: BigDecimal? = null,
) {
    init {
        require(latitude.abs() <= BigDecimal("90") && longitude.abs() <= BigDecimal("180"))
    }
}
