package us.myong.openhealth.domain.model

public enum class ReferralUrgency(
    public val code: String,
) {
    ROUTINE("routine"),
    URGENT("urgent"),
    EMERGENT("emergent"),
}
