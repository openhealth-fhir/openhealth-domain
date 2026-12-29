package us.myong.openhealth.domain.model

/** Local facility categories from the original OpenHealth directory. A provider class code is independent. */
public enum class FacilityType(
    public val code: String,
) {
    PHARMACY("pharmacy"),
    DENTAL("dental"),
    ORIENTAL_MEDICINE("oriental_medicine"),
    HOSPITAL("hospital"),
    CLINIC("clinic"),
    TESTING_FACILITY("testing_facility"),
    ;

    public companion object {
        public fun from(code: String): FacilityType? = entries.find { it.code == code }
    }
}
