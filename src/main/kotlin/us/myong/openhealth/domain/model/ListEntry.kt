package us.myong.openhealth.domain.model

public data class ListEntry(
    public val item: RecordLink<*>,
    public val flag: CodeableConcept? = null,
    public val deleted: Boolean? = null,
    public val date: ClinicalTime? = null,
)
