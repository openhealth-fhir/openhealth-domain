package us.myong.openhealth.domain.model

import java.math.BigDecimal

public data class WorkoutSet(
    public val exercise: CodeableConcept,
    public val repetitions: Int,
    public val loadKg: BigDecimal? = null,
    public val kind: Code? = null,
) {
    init {
        require(repetitions > 0 && (loadKg == null || loadKg.signum() >= 0))
    }
}
