package us.myong.openhealth.domain.model

public data class EncounterDiagnosis(
    public val condition: ConditionId,
    public val use: CodeableConcept? = null,
    public val rank: Int? = null,
) {
    init {
        require(rank == null || rank > 0)
    }
}
