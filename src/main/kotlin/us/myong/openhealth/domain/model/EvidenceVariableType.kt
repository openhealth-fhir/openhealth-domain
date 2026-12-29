package us.myong.openhealth.domain.model

public enum class EvidenceVariableType(
    wire: String,
) : BoundCode {
    DICHOTOMOUS("dichotomous"),
    CONTINUOUS("continuous"),
    DESCRIPTIVE("descriptive"),
    ;

    override val code: Code = Code(wire)
}
