package us.myong.openhealth.domain.model

public data class VaccinationProtocol(
    public val diseases: ImmutableList<CodeableConcept>,
    public val doseNumber: Int,
    public val seriesDoses: Int? = null,
    public val series: String? = null,
) {
    init {
        require(diseases.isNotEmpty())
        require(doseNumber > 0 && (seriesDoses == null || seriesDoses > 0))
        require(series == null || series.isNotBlank())
    }
}
