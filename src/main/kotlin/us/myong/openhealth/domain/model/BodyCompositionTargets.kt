package us.myong.openhealth.domain.model

import java.math.BigDecimal

/** Signed adjustments in kilograms are goals, separate from the observed panel. */
public data class BodyCompositionTargets(
    public val weightKg: BigDecimal? = null,
    public val weightChangeKg: BigDecimal? = null,
    public val fatChangeKg: BigDecimal? = null,
    public val muscleChangeKg: BigDecimal? = null,
) {
    init {
        require(listOfNotNull(weightKg, weightChangeKg, fatChangeKg, muscleChangeKg).isNotEmpty())
        require(weightKg == null || weightKg.signum() > 0)
    }
}
