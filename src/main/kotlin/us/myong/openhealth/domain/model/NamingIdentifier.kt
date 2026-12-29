package us.myong.openhealth.domain.model

public data class NamingIdentifier(
    public val type: NamingIdentifierType,
    public val value: String,
    public val preferred: Boolean? = null,
    public val period: ClinicalPeriod? = null,
) {
    init {
        require(value.isNotBlank())
    }
}
