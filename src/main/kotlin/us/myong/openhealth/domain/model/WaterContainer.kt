package us.myong.openhealth.domain.model

public data class WaterContainer(
    public val key: Code,
    public val name: String,
    public val volumeMl: Int,
) {
    init {
        require(name.isNotBlank() && volumeMl > 0)
    }
}
