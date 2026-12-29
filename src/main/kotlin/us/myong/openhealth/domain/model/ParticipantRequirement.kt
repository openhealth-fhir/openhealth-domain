package us.myong.openhealth.domain.model

public enum class ParticipantRequirement(
    wire: String,
) : BoundCode {
    REQUIRED("required"),
    OPTIONAL("optional"),
    INFORMATION_ONLY("information-only"),
    ;

    override val code: Code = Code(wire)
}
