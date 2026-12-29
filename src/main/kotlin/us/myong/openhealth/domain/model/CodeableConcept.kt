package us.myong.openhealth.domain.model

/** Original text can stand alone or accompany translations in several coding systems. */
public data class CodeableConcept(
    public val codings: ImmutableList<Coding> = immutableListOf(),
    public val text: String? = null,
) {
    public val knownTerms: ImmutableList<MedicalTerm> get() =
        ImmutableList(
            codings.mapNotNull { it.knownTerm }.distinct(),
        )

    public fun contains(term: MedicalTerm): Boolean = codings.any(term::matches)

    init {
        require(text == null || text.isNotBlank())
        require(codings.isNotEmpty() || text != null) { "A coding or original text is required" }
    }

    public fun contains(
        system: Namespace,
        code: Code,
    ): Boolean = codings.any { it.system == system && it.code == code }
}
