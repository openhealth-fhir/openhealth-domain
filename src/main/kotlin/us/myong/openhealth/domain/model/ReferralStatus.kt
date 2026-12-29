package us.myong.openhealth.domain.model

public enum class ReferralStatus(
    public val code: String,
) {
    PENDING("pending"),
    ACCEPTED("accepted"),
    COMPLETED("completed"),
    DECLINED("declined"),
}
