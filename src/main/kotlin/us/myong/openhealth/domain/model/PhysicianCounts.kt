package us.myong.openhealth.domain.model

public data class PhysicianCounts(
    public val total: Int? = null,
    public val general: Int? = null,
    public val specialists: Int? = null,
    public val koreanMedicine: Int? = null,
    public val dentists: Int? = null,
) {
    init {
        val counts = listOfNotNull(total, general, specialists, koreanMedicine, dentists)
        require(counts.isNotEmpty() && counts.all { it >= 0 })
        if (total != null) require(counts.all { it <= total })
    }
}
