package us.myong.openhealth.domain.model

public enum class MetricOperationalStatus(
    wire: String,
) : BoundCode {
    ON("on"),
    OFF("off"),
    STANDBY("standby"),
    ENTERED_IN_ERROR("entered-in-error"),
    ;

    override val code: Code = Code(wire)
}
