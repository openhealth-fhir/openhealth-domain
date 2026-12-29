package us.myong.openhealth.domain.model

public enum class Confidentiality(
    wire: String,
) : BoundCode {
    UNRESTRICTED("U"),
    LOW("L"),
    MODERATE("M"),
    NORMAL("N"),
    RESTRICTED("R"),
    VERY_RESTRICTED("V"),
    ;

    override val code: Code = Code(wire)
}
