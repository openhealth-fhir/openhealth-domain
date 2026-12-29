package us.myong.openhealth.domain.model

import java.time.Instant

public data class ActionContext(
    public val requestId: Identifier,
    public val actorType: ActorType,
    public val actorId: Identifier,
    public val source: RecordSource,
    public val occurredAt: Instant,
    public val recordedAt: Instant,
    public val sourceRef: Identifier? = null,
) {
    init {
        require(source == RecordSource.MANUAL || sourceRef != null)
    }

    internal fun requireHuman() {
        require(actorType == ActorType.OPERATOR || actorType == ActorType.LOCAL_USER) { "Human decision required" }
    }
}
