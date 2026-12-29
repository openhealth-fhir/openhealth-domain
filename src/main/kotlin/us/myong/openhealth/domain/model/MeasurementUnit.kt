package us.myong.openhealth.domain.model

public data class MeasurementUnit(
    public val display: String? = null,
    public val code: Code? = null,
    public val system: Namespace? = null,
) {
    init {
        require(display == null || display.isNotBlank())
        require(display != null || code != null)
        require((code == null) == (system == null)) { "A coded unit needs both code and system" }
    }

    internal fun equivalentTo(other: MeasurementUnit): Boolean =
        if (system != null && other.system != null) system == other.system && code == other.code else this == other
}
