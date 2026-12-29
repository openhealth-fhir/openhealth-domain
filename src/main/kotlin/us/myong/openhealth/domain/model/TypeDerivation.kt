package us.myong.openhealth.domain.model

public enum class TypeDerivation(
    wire: String,
) : BoundCode {
    SPECIALIZATION("specialization"),
    CONSTRAINT("constraint"),
    ;

    override val code: Code = Code(wire)
}
