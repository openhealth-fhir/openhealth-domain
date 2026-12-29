package us.myong.openhealth.domain.model

public data class RecordRevision(
    public val target: RecordVersion,
    public val patientId: PatientId,
    public val action: RecordChange,
    public val context: ActionContext,
    public val reason: CodeableConcept? = null,
) {
    init {
        require(action == RecordChange.CREATED || reason != null)
        require((action == RecordChange.CREATED) == (target.version == 1L))
        target.requirePatient(patientId)
        if (action == RecordChange.VOIDED || action == RecordChange.MARKED_IN_ERROR) context.requireHuman()
    }
}
