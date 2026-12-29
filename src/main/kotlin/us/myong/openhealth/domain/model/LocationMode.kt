package us.myong.openhealth.domain.model

public enum class LocationMode(
    wire: String,
) : BoundCode {
    INSTANCE("instance"),
    KIND("kind"),
    ;

    override val code: Code = Code(wire)
}
