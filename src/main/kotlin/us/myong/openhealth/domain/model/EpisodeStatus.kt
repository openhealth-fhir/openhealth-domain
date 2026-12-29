package us.myong.openhealth.domain.model

public enum class EpisodeStatus(
    wire: String,
) : BoundCode {
    PLANNED("planned"),
    WAITLIST("waitlist"),
    ACTIVE("active"),
    ON_HOLD("onhold"),
    FINISHED("finished"),
    CANCELLED("cancelled"),
    ENTERED_IN_ERROR("entered-in-error"),
    ;

    override val code: Code = Code(wire)
}
