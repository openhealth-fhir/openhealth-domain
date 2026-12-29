package us.myong.openhealth.domain.model

public data class SignedNote(
    public val version: Long,
    public val content: SoapNote,
    public val author: PractitionerId,
    public val context: ActionContext,
    public val amendmentReason: CodeableConcept? = null,
) {
    init {
        require(version > 0 && (version == 1L) == (amendmentReason == null))
        context.requireHuman()
    }
}
