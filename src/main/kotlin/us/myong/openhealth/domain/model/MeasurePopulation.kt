package us.myong.openhealth.domain.model

public data class MeasurePopulation(
    public val code: CodeableConcept,
    public val criteria: Code,
    public val description: String? = null,
)
