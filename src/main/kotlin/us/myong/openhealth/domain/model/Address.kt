package us.myong.openhealth.domain.model

public data class Address(
    public val lines: ImmutableList<String> = immutableListOf(),
    public val city: String? = null,
    public val district: String? = null,
    public val state: String? = null,
    public val postalCode: String? = null,
    public val country: String? = null,
    public val text: String? = null,
    public val use: AddressUse? = null,
    public val type: AddressType? = null,
    public val period: ClinicalPeriod? = null,
) {
    init {
        val parts = lines + listOfNotNull(city, district, state, postalCode, country, text)
        require(parts.isNotEmpty() && parts.none(String::isBlank))
    }
}
