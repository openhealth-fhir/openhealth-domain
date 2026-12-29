package us.myong.openhealth.domain.model

public enum class NoteType(
    public val code: String,
) {
    INITIAL("initial"),
    PROGRESS("progress"),
    FOLLOW_UP("followup"),
    CONSULTATION("consultation"),
    PROCEDURE("procedure"),
    DISCHARGE("discharge"),
}
