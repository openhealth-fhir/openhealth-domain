package us.myong.openhealth.domain.model

public data class Coordinates(
    public val latitude: Double,
    public val longitude: Double,
) {
    init {
        require(latitude in -90.0..90.0 && longitude in -180.0..180.0)
    }
}
