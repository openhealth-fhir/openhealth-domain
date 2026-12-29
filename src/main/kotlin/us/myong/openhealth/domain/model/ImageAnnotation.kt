package us.myong.openhealth.domain.model

import java.math.BigDecimal

/** Coordinates are fractions of the original width and height, independent of displayed zoom. */
public data class ImageAnnotation(
    public val x: BigDecimal,
    public val y: BigDecimal,
    public val label: String,
) {
    init {
        require(x in BigDecimal.ZERO..BigDecimal.ONE && y in BigDecimal.ZERO..BigDecimal.ONE)
        require(label.isNotBlank())
    }
}
