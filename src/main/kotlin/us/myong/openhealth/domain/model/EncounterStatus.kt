package us.myong.openhealth.domain.model

public enum class EncounterStatus(
    wire: String,
) : BoundCode {
    PLANNED("planned"),
    ARRIVED("arrived"),
    TRIAGED("triaged"),
    IN_PROGRESS("in-progress"),
    ON_LEAVE("onleave"),
    FINISHED("finished"),
    CANCELLED("cancelled"),
    ENTERED_IN_ERROR("entered-in-error"),
    UNKNOWN("unknown"),
    ;

    override val code: Code = Code(wire)
}
