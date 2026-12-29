package us.myong.openhealth.domain.model

public enum class ActivityMetric(
    public val code: Code,
) {
    STEPS(Code("steps")),
    FLIGHTS_CLIMBED(Code("flights-climbed")),
}
