package us.myong.openhealth.domain.model

public data class Ratio(
    public val numerator: Quantity,
    public val denominator: Quantity,
) {
    init {
        require(denominator.value.signum() != 0) { "Zero denominator" }
    }
}
