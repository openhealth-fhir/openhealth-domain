package us.myong.openhealth.domain.model

public typealias IdentityReconciliationId = Id<IdentityReconciliation>

public class IdentityReconciliation(
    id: IdentityReconciliationId = IdentityReconciliationId(),
    public val memberId: MemberId,
    public val identity: SourceIdentity,
) : AggregateRoot<IdentityReconciliation>(id) {
    public var history: ImmutableList<IdentityDecision> = immutableListOf()
        private set

    public val state: IdentityState get() = history.lastOrNull()?.state ?: IdentityState.UNMATCHED

    public val linkedPatient: PatientId?
        get() =
            when (state) {
                IdentityState.UNMATCHED, IdentityState.CANDIDATE -> null
                else -> history.last().patientId
            }

    public fun propose(
        candidate: PatientId,
        context: ActionContext,
        reason: CodeableConcept,
    ) {
        check(state == IdentityState.UNMATCHED)
        record(IdentityState.CANDIDATE, candidate, context, reason)
    }

    public fun confirm(
        context: ActionContext,
        reason: CodeableConcept,
    ) {
        check(state == IdentityState.CANDIDATE)
        record(IdentityState.LINKED, history.last().patientId, context, reason)
    }

    public fun rejectCandidate(
        context: ActionContext,
        reason: CodeableConcept,
    ) {
        check(state == IdentityState.CANDIDATE)
        record(IdentityState.UNMATCHED, history.last().patientId, context, reason)
    }

    public fun mergeInto(
        canonical: PatientId,
        context: ActionContext,
        reason: CodeableConcept,
    ) {
        check(state == IdentityState.LINKED || state == IdentityState.SPLIT)
        require(canonical != linkedPatient)
        record(IdentityState.MERGED, canonical, context, reason)
    }

    public fun requestSplit(
        context: ActionContext,
        reason: CodeableConcept,
    ) {
        check(state == IdentityState.MERGED)
        record(IdentityState.SPLIT_PENDING, history.last().patientId, context, reason)
    }

    public fun confirmSplit(
        context: ActionContext,
        reason: CodeableConcept,
    ) {
        check(state == IdentityState.SPLIT_PENDING)
        val original = history.last { it.state == IdentityState.LINKED || it.state == IdentityState.SPLIT }
        record(IdentityState.SPLIT, original.patientId, context, reason)
    }

    public fun cancelSplit(
        context: ActionContext,
        reason: CodeableConcept,
    ) {
        check(state == IdentityState.SPLIT_PENDING)
        record(IdentityState.MERGED, history.last().patientId, context, reason)
    }

    private fun record(
        state: IdentityState,
        patient: PatientId,
        context: ActionContext,
        reason: CodeableConcept,
    ) {
        if (state != IdentityState.CANDIDATE) {
            context.requireHuman()
        }
        require(history.none { it.context.requestId == context.requestId })
        require(history.lastOrNull()?.let { context.recordedAt >= it.context.recordedAt } != false)
        val decision = IdentityDecision(state, patient, context, reason)
        history = ImmutableList(history + decision)
        record(IdentityDecisionRecorded(id, memberId, decision))
    }
}
