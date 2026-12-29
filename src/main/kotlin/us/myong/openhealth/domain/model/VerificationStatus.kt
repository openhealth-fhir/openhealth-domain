package us.myong.openhealth.domain.model

public enum class VerificationStatus(
    wire: String,
) : BoundCode {
    ATTESTED("attested"),
    VALIDATED("validated"),
    IN_PROCESS("in-process"),
    REQUIRED("req-revalid"),
    VALIDATION_FAILED("val-fail"),
    REVALIDATION_FAILED("reval-fail"),
    ;

    override val code: Code = Code(wire)
}
