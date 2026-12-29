package us.myong.openhealth.domain.model

public data class SymptomEntry(
    public val symptom: CodeableConcept,
    public val severity: SymptomSeverity? = null,
    public val site: CodeableConcept? = null,
    public val duration: String? = null,
    public val frequency: String? = null,
    public val notes: String? = null,
) {
    public val knownSymptom: KcdSymptom? get() = symptom.knownTerms.filterIsInstance<KcdSymptom>().singleOrNull()

    init {
        require(listOfNotNull(duration, frequency, notes).none(String::isBlank))
    }
}
