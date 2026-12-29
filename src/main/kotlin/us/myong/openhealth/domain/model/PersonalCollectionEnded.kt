package us.myong.openhealth.domain.model

import java.time.Instant

public data class PersonalCollectionEnded(
    public val collection: PersonalCollection,
    public val status: CollectionStatus,
    public val endedAt: Instant,
    public val counts: ImportCounts? = null,
    public val coverage: MeasurementCoverage? = null,
    public val reason: Code? = null,
) : DomainEvent<PersonalConnection> {
    override val aggregateId: PersonalConnectionId get() = collection.connectionId

    init {
        require(endedAt >= collection.startedAt)
        require(
            (status == CollectionStatus.COMPLETED || status == CollectionStatus.REVIEW_REQUIRED) == (counts != null),
        )
        require((counts == null) == (reason != null))
        require((status == CollectionStatus.REVIEW_REQUIRED) == ((counts?.review ?: 0) > 0))
        require(coverage == null || counts != null)
    }
}
