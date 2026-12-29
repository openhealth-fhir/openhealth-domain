package us.myong.openhealth.domain.model

public data class ContactPoint(
    public val system: ContactSystem,
    public val value: String,
    public val use: ContactUse? = null,
    public val rank: Int? = null,
    public val period: ClinicalPeriod? = null,
) {
    init {
        require(value.isNotBlank())
        require(rank == null || rank > 0)
    }
}
