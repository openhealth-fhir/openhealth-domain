package us.myong.openhealth.domain.model

import java.math.BigDecimal

public data class LensSpecification(
    public val product: CodeableConcept,
    public val eye: Eye,
    public val sphere: BigDecimal? = null,
    public val cylinder: BigDecimal? = null,
    public val axis: Int? = null,
    public val addition: BigDecimal? = null,
) {
    init {
        require(axis == null || axis in 0..180)
    }
}
