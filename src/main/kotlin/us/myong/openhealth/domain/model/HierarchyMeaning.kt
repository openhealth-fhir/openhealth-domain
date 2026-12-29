package us.myong.openhealth.domain.model

public enum class HierarchyMeaning(
    wire: String,
) : BoundCode {
    GROUPED_BY("grouped-by"),
    IS_A("is-a"),
    PART_OF("part-of"),
    CLASSIFIED_WITH("classified-with"),
    ;

    override val code: Code = Code(wire)
}
