package us.myong.openhealth.domain.model

public enum class SearchModifier(
    wire: String,
) : BoundCode {
    MISSING("missing"),
    EXACT("exact"),
    CONTAINS("contains"),
    NOT("not"),
    TEXT("text"),
    IN("in"),
    NOT_IN("not-in"),
    BELOW("below"),
    ABOVE("above"),
    TYPE("type"),
    IDENTIFIER("identifier"),
    OF_TYPE("ofType"),
    ;

    override val code: Code = Code(wire)
}
