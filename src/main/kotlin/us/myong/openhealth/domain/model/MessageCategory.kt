package us.myong.openhealth.domain.model

public enum class MessageCategory(
    wire: String,
) : BoundCode {
    CONSEQUENCE("consequence"),
    CURRENCY("currency"),
    NOTIFICATION("notification"),
    ;

    override val code: Code = Code(wire)
}
