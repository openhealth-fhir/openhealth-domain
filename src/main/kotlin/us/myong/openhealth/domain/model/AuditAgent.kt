package us.myong.openhealth.domain.model

public data class AuditAgent(
    public val who: RecordLink<*>,
    public val requestor: Boolean,
    public val role: CodeableConcept? = null,
)
