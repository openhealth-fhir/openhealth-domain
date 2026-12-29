package us.myong.openhealth.domain.model

public data class ObservationComponent(
    public val code: CodeableConcept,
    public val result: ObservationResult? = null,
    public val interpretations: ImmutableList<CodeableConcept> = immutableListOf(),
    public val referenceRanges: ImmutableList<ReferenceRange> = immutableListOf(),
)
