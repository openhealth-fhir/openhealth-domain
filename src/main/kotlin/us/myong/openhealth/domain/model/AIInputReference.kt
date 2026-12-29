package us.myong.openhealth.domain.model

public data class AIInputReference(
    public val patientId: PatientId,
    public val source: Namespace,
    public val key: Code,
)
