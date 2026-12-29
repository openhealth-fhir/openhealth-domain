package us.myong.openhealth.domain.model

public data class ConditionStage(
    public val summary: CodeableConcept,
    public val type: CodeableConcept? = null,
    public val assessments: ImmutableList<ObservationId> = immutableListOf(),
)
