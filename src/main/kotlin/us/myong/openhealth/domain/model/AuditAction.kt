package us.myong.openhealth.domain.model

public enum class AuditAction(
    wire: String,
) : BoundCode {
    CREATE("C"),
    READ("R"),
    UPDATE("U"),
    DELETE("D"),
    EXECUTE("E"),
    ;

    override val code: Code = Code(wire)
}
