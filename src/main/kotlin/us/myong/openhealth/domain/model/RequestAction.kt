package us.myong.openhealth.domain.model

public data class RequestAction(
    public val title: String,
    public val request: RecordLink<*>,
    public val timing: ClinicalTiming? = null,
) {
    init {
        require(title.isNotBlank())
    }
}
