package us.myong.openhealth.domain.model

/** Append-only legal history. Each version points at an immutable content snapshot held by an adapter. */
public class RecordHistory(
    public val record: RecordLink<*>,
    public val patientId: PatientId,
    created: ActionContext,
    public val category: CodeableConcept,
    public val sensitive: Boolean,
) {
    public var revisions: ImmutableList<RecordRevision> =
        immutableListOf(RecordRevision(RecordVersion(record, 1), patientId, RecordChange.CREATED, created))
        private set

    public var state: RecordState = RecordState.CURRENT
        private set

    public fun change(
        expectedVersion: Long,
        action: RecordChange,
        context: ActionContext,
        reason: CodeableConcept,
    ): RecordRevision {
        val previous = revisions.last()
        check(previous.target.version == expectedVersion) { "Stale record version" }
        check(state == RecordState.CURRENT || state == RecordState.HIDDEN)
        require(revisions.none { it.context.requestId == context.requestId })
        require(context.recordedAt >= previous.context.recordedAt)
        val next =
            when (action) {
                RecordChange.CREATED -> error("Record already exists")
                RecordChange.AMENDED -> state
                RecordChange.HIDDEN -> {
                    check(state == RecordState.CURRENT)
                    RecordState.HIDDEN
                }
                RecordChange.RESTORED -> {
                    check(state == RecordState.HIDDEN)
                    RecordState.CURRENT
                }
                RecordChange.VOIDED -> RecordState.VOIDED
                RecordChange.MARKED_IN_ERROR -> RecordState.ENTERED_IN_ERROR
            }
        val revision = RecordRevision(RecordVersion(record, expectedVersion + 1), patientId, action, context, reason)
        revisions = ImmutableList(revisions + revision)
        state = next
        return revision
    }
}
