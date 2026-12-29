package us.myong.openhealth.domain.model

public enum class AuditOutcome(
    wire: String,
) : BoundCode {
    SUCCESS("0"),
    MINOR_FAILURE("4"),
    SERIOUS_FAILURE("8"),
    MAJOR_FAILURE("12"),
    ;

    override val code: Code = Code(wire)
}
