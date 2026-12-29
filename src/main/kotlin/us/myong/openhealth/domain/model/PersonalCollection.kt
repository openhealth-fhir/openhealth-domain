package us.myong.openhealth.domain.model

import java.time.Instant

public data class PersonalCollection(
    public val connectionId: PersonalConnectionId,
    public val subject: PersonalSubject,
    public val provider: PersonalProvider,
    public val sequence: Long,
    public val trigger: CollectionTrigger,
    public val startedAt: Instant,
    public val since: Instant?,
    public val batchId: ImportBatchId = ImportBatchId(),
) {
    init {
        require(sequence > 0 && (since == null || since <= startedAt))
        require(sequence != 1L || since == null) { "A first collection has no previous success" }
        // Validate historical UUID spelling without replacing the stored key on retry.
        require(batchId.value.lowercase().canonicalUuid() != null || batchId.value == "${connectionId.value}.$sequence")
    }

    public fun newBatch(): ImportBatch =
        ImportBatch(batchId, provider.namespace, Identifier(batchId.value, provider.namespace), collection = this)
}
