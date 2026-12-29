package us.myong.openhealth.domain.model

public enum class ReferralType(
    public val code: String,
) {
    REFERRAL("referral"),
    RETURN("return"),
    SECOND_OPINION("second_opinion"),
    EMERGENCY("emergency"),
}
