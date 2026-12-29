package us.myong.openhealth.domain.model

import java.math.BigDecimal

public data class Prediction(
    public val outcome: CodeableConcept,
    public val probability: BigDecimal? = null,
    public val qualitativeRisk: CodeableConcept? = null,
    public val period: ClinicalPeriod? = null,
) {
    init {
        require(probability != null || qualitativeRisk != null)
        require(probability == null || probability in BigDecimal.ZERO..BigDecimal.ONE)
    }
}
