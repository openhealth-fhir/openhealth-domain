package us.myong.openhealth.domain.model

public enum class XPathUsage(
    wire: String,
) : BoundCode {
    NORMAL("normal"),
    PHONETIC("phonetic"),
    NEARBY("nearby"),
    DISTANCE("distance"),
    OTHER("other"),
    ;

    override val code: Code = Code(wire)
}
