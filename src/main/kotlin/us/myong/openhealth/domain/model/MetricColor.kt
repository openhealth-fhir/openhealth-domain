package us.myong.openhealth.domain.model

public enum class MetricColor(
    wire: String,
) : BoundCode {
    BLACK("black"),
    RED("red"),
    GREEN("green"),
    YELLOW("yellow"),
    BLUE("blue"),
    MAGENTA("magenta"),
    CYAN("cyan"),
    WHITE("white"),
    ;

    override val code: Code = Code(wire)
}
