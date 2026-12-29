package us.myong.openhealth.domain.model

public data class SoapNote(
    public val subjective: String? = null,
    public val objective: String? = null,
    public val assessment: String? = null,
    public val plan: String? = null,
) {
    init {
        val sections = listOfNotNull(subjective, objective, assessment, plan)
        require(sections.isNotEmpty() && sections.none(String::isBlank))
    }
}
