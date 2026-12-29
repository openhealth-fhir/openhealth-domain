package us.myong.openhealth.domain.model

public data class IdentityDecision(
    public val state: IdentityState,
    public val patientId: PatientId,
    public val context: ActionContext,
    public val reason: CodeableConcept,
)
