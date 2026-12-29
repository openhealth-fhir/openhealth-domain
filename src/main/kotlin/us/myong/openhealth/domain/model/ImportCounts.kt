package us.myong.openhealth.domain.model

public data class ImportCounts(
    public val created: Int,
    public val updated: Int,
    public val unchanged: Int,
    public val review: Int,
) {
    init {
        require(minOf(created, updated, unchanged, review) >= 0)
        require(created.toLong() + updated + unchanged + review <= Int.MAX_VALUE) { "Import total exceeds Int range" }
    }

    public val total: Int get() = created + updated + unchanged + review
}
