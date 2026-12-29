package us.myong.openhealth.domain.model

import java.math.BigDecimal

public data class EvidenceEstimate(
    public val type: CodeableConcept,
    public val value: BigDecimal,
    public val unit: MeasurementUnit? = null,
    public val sampleSize: Int? = null,
) {
    init {
        require(sampleSize == null || sampleSize > 0)
    }
}
