package us.myong.openhealth.domain.model

public data class ProvenanceEntity(
    public val role: ProvenanceRole,
    public val what: RecordVersion,
)
