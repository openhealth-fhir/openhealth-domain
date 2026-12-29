package us.myong.openhealth.domain.model

public data class QuantityRange(
    public val low: Quantity? = null,
    public val high: Quantity? = null,
) {
    init {
        require(low != null || high != null)
        require(low?.comparator == null && high?.comparator == null)
        if (low != null && high != null) {
            require(low.unit == high.unit || (high.unit != null && low.unit?.equivalentTo(high.unit) == true)) {
                "Range bounds must use the same unit"
            }
            require(low.value <= high.value) { "Range is reversed" }
        }
    }
}
