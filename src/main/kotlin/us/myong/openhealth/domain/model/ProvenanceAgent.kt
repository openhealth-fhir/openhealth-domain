package us.myong.openhealth.domain.model

public data class ProvenanceAgent(
    public val who: RecordLink<*>,
    public val role: CodeableConcept? = null,
    public val onBehalfOf: RecordLink<*>? = null,
) {
    init {
        require(who != onBehalfOf)
    }
}
