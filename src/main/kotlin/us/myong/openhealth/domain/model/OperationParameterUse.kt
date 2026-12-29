package us.myong.openhealth.domain.model

public enum class OperationParameterUse(
    wire: String,
) : BoundCode {
    IN("in"),
    OUT("out"),
    ;

    override val code: Code = Code(wire)
}
