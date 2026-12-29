package us.myong.openhealth.domain.model

public sealed interface PlannedActivity {
    public data class Service(
        public val requestId: ServiceRequestId,
    ) : PlannedActivity

    public data class Medication(
        public val requestId: MedicationRequestId,
    ) : PlannedActivity

    public data class Instruction(
        public val code: CodeableConcept,
        public val schedule: Schedule? = null,
        public val performer: CareProvider? = null,
        public val doNotPerform: Boolean? = null,
    ) : PlannedActivity
}
