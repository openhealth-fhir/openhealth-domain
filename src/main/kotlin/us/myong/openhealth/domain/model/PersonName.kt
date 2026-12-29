package us.myong.openhealth.domain.model

public data class PersonName(
    public val text: String? = null,
    public val family: String? = null,
    public val given: ImmutableList<String> = immutableListOf(),
    public val prefixes: ImmutableList<String> = immutableListOf(),
    public val suffixes: ImmutableList<String> = immutableListOf(),
    public val use: NameUse? = null,
    public val period: ClinicalPeriod? = null,
) {
    init {
        require(text != null || family != null || given.isNotEmpty())
        require((listOfNotNull(text, family) + given + prefixes + suffixes).none(String::isBlank))
    }

    /** Prefer the supplied display form. Ordering is explicit when only components are available. */
    public fun display(order: NameOrder): String {
        text?.let { return it }
        val surname = listOfNotNull(family)
        val parts = if (order == NameOrder.FAMILY_FIRST) surname + given else given + surname
        return (prefixes + parts + suffixes).joinToString(" ")
    }
}
