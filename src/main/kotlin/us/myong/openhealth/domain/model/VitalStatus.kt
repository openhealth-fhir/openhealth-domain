package us.myong.openhealth.domain.model

public sealed interface VitalStatus {
    public data object Alive : VitalStatus

    public data class Deceased(
        public val whenDied: ClinicalTime? = null,
    ) : VitalStatus
}
