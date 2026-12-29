package us.myong.openhealth.domain.model

public enum class PersonalProvider(
    public val code: String,
    namespace: String = "urn:openhealth:provider:$code",
) {
    MY_HEALTH_WAY("myhealthway"),
    IN_BODY("inbody"),
    MEDICHECK("medicheck"),
    SSOCCARE("ssoccare"),
    GOV24("gov24"),
    HIRA("hira"),
    NHIS("nhis"),
    APPLE_HEALTH("apple-health"),
    GARMIN("garmin"),
    FITBIT("fitbit"),
    WITHINGS("withings"),
    POLAR("polar"),
    STRAVA("strava"),
    HYUNDAI_CARD("hyundaicard"),
    PAY_INFO("payinfo"),
    HEALTH_CONNECT("health-connect"),
    OURA("oura"),
    RED_CONNECT("redconnect"),
    GOODOC("goodoc", "urn:openhealth:goodoc"),
    DDOCDOC("ddocdoc", "urn:openhealth:ddocdoc"),
    ;

    public val namespace: Namespace = Namespace(namespace)

    internal fun accepts(key: SourceRecordKey): Boolean =
        when (this) {
            HYUNDAI_CARD, PAY_INFO ->
                key.type in setOf(Invoice::class, PaymentNotice::class, PaymentReconciliation::class)
            else -> true
        }
}
