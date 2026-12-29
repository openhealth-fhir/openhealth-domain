package us.myong.openhealth.domain.model

public data class PopulationCount(
    public val code: CodeableConcept,
    public val count: Int,
) {
    init {
        require(count >= 0)
    }
}
