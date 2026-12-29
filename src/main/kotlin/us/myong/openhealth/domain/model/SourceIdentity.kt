package us.myong.openhealth.domain.model

/** One upstream identity can acquire several exchange IDs over time. */
public data class SourceIdentity(
    public val provider: Namespace,
    public val personId: Identifier,
    public val exchangeId: String,
) {
    init {
        require(exchangeId.isNotBlank())
    }

    public fun requiresReviewAgainst(other: SourceIdentity): Boolean =
        provider == other.provider &&
            personId.system == other.personId.system &&
            personId.value == other.personId.value &&
            exchangeId != other.exchangeId
}
