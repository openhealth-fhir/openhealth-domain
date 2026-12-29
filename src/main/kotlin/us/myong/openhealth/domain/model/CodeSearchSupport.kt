package us.myong.openhealth.domain.model

public enum class CodeSearchSupport(
    wire: String,
) : BoundCode {
    EXPLICIT("explicit"),
    ALL("all"),
    ;

    override val code: Code = Code(wire)
}
