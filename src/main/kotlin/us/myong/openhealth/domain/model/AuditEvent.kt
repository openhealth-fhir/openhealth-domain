package us.myong.openhealth.domain.model

import java.time.Instant

public typealias AuditEventId = Id<AuditEvent>

public class AuditEvent(
    id: AuditEventId = AuditEventId(),
    public val type: Coding,
    public val action: AuditAction,
    public val recorded: Instant,
    public val agents: ImmutableList<AuditAgent>,
    public val source: RecordLink<*>,
    public val outcome: AuditOutcome,
    public val patientId: PatientId? = null,
    public val entities: ImmutableList<RecordVersion> = immutableListOf(),
    public val purpose: Coding? = null,
    public val requestId: Identifier? = null,
    public val reason: CodeableConcept? = null,
) : AggregateRoot<AuditEvent>(id) {
    init {
        require(agents.isNotEmpty())
    }
}
