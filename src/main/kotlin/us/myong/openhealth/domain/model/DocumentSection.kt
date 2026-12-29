package us.myong.openhealth.domain.model

public data class DocumentSection(
    public val title: String,
    public val code: CodeableConcept? = null,
    public val narrative: String? = null,
    public val entries: ImmutableList<RecordLink<*>> = immutableListOf(),
    public val emptyReason: CodeableConcept? = null,
) {
    init {
        require(title.isNotBlank() && (narrative == null || narrative.isNotBlank()))
        require(narrative != null || entries.isNotEmpty() || emptyReason != null)
        require(entries.isEmpty() || emptyReason == null)
    }
}
