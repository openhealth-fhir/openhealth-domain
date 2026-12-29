package us.myong.openhealth.domain.model

public enum class ProductStatus(
    wire: String,
) : BoundCode {
    AVAILABLE("available"),
    UNAVAILABLE("unavailable"),
    ;

    override val code: Code = Code(wire)
}
