package us.myong.openhealth.domain.model

public enum class MessageResponseRequest(
    wire: String,
) : BoundCode {
    ALWAYS("always"),
    ON_ERROR("on-error"),
    NEVER("never"),
    ON_SUCCESS("on-success"),
    ;

    override val code: Code = Code(wire)
}
