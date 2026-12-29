package us.myong.openhealth.domain.model

public enum class TrackingStatus(
    public val code: String,
) {
    SUSPECTED("suspected"),
    CLINICALLY_ESTIMATED("clinically_estimated"),
    DIAGNOSED("diagnosed"),
    IMPROVING("improving"),
    IN_REMISSION("in_remission"),
    CURED("cured"),
    CHRONIC_MANAGED("chronic_managed"),
    INACTIVE("inactive"),
}
