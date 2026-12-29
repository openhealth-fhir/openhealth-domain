package us.myong.openhealth.domain.model

import java.math.BigDecimal

/** The selected VOI window is display metadata. Pixel values and image files stay in the imaging adapter. */
public data class DicomWindow(
    public val center: BigDecimal,
    public val width: BigDecimal,
    public val label: String? = null,
) {
    init {
        require(width.signum() > 0)
        require(label == null || label.isNotBlank())
    }
}
