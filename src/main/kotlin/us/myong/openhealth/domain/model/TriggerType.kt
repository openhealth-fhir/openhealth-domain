package us.myong.openhealth.domain.model

public enum class TriggerType(
    wire: String,
) : BoundCode {
    NAMED_EVENT("named-event"),
    PERIODIC("periodic"),
    DATA_CHANGED("data-changed"),
    DATA_ADDED("data-added"),
    DATA_MODIFIED("data-modified"),
    DATA_REMOVED("data-removed"),
    DATA_ACCESSED("data-accessed"),
    DATA_ACCESS_ENDED("data-access-ended"),
    ;

    override val code: Code = Code(wire)
}
