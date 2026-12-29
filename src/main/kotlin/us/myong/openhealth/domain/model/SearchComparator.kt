package us.myong.openhealth.domain.model

public enum class SearchComparator(
    wire: String,
) : BoundCode {
    EQUAL("eq"),
    NOT_EQUAL("ne"),
    GREATER_THAN("gt"),
    LESS_THAN("lt"),
    GREATER_OR_EQUAL("ge"),
    LESS_OR_EQUAL("le"),
    STARTS_AFTER("sa"),
    ENDS_BEFORE("eb"),
    APPROXIMATE("ap"),
    ;

    override val code: Code = Code(wire)
}
