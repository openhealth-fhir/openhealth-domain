package us.myong.openhealth.domain.model

import java.time.Instant

public typealias PersonalConnectionId = Id<PersonalConnection>

/** A member's grant and single in-flight collection. History lives in the event store. */
public class PersonalConnection internal constructor(
    id: PersonalConnectionId = PersonalConnectionId(),
    public val subject: PersonalSubject,
    public val provider: PersonalProvider,
    grant: ConnectionGrant,
    private var activation: Long,
) : AggregateRoot<PersonalConnection>(id) {
    public var grant: ConnectionGrant = grant
        private set
    public var current: PersonalCollection? = null
        private set
    public var lastOutcome: PersonalCollectionEnded? = null
        private set
    public var lastSuccessfulStart: Instant? = null
        private set
    private var revokedAt: Instant? = null
    private var changedAt = grant.authorizedAt

    public fun snapshot(): PersonalConnectionState =
        PersonalConnectionState(
            id,
            subject,
            provider,
            grant,
            activation,
            current,
            lastOutcome,
            lastSuccessfulStart,
            revokedAt,
        )

    public companion object {
        public fun restore(
            profile: PersonalProfile,
            state: PersonalConnectionState,
        ): PersonalConnection {
            require(profile.memberId == state.subject.memberId && profile.patientId == state.subject.patientId)
            require(ConnectionRegistration(state.provider, state.id) in profile.connections)
            require(state.activation <= profile.activation)
            return PersonalConnection(state.id, state.subject, state.provider, state.grant, state.activation).apply {
                current = state.current
                lastOutcome = state.lastOutcome
                lastSuccessfulStart = state.lastSuccessfulStart
                revokedAt = state.revokedAt
                changedAt = state.lastChange
            }
        }
    }

    public fun status(at: Instant): ConnectionStatus {
        require(at >= changedAt)
        return when {
            revokedAt != null -> ConnectionStatus.REVOKED
            grant.expiresAt?.let { at >= it } == true -> ConnectionStatus.EXPIRED
            else -> ConnectionStatus.ACTIVE
        }
    }

    public fun authorize(
        profile: PersonalProfile,
        grant: ConnectionGrant,
    ) {
        requireRegistration(profile)
        profile.requireActiveSince(grant.authorizedAt)
        check(current == null)
        require(grant.authorizedAt >= changedAt)
        if (revokedAt != null || activation != profile.activation) lastSuccessfulStart = null
        activation = profile.activation
        this.grant = grant
        revokedAt = null
        changedAt = grant.authorizedAt
    }

    private fun requireRegistration(profile: PersonalProfile) {
        profile.requireOwner(subject)
        require(ConnectionRegistration(provider, id) in profile.connections)
    }

    private fun requireAccess(
        profile: PersonalProfile,
        at: Instant,
    ) {
        requireRegistration(profile)
        check(activation == profile.activation && status(at) == ConnectionStatus.ACTIVE)
    }

    public fun start(
        profile: PersonalProfile,
        at: Instant,
        trigger: CollectionTrigger = CollectionTrigger.MANUAL,
    ): PersonalCollection {
        requireAccess(profile, at)
        check(current == null && (trigger == CollectionTrigger.MANUAL || grant.automatic))
        val sequence = Math.incrementExact(lastOutcome?.collection?.sequence ?: 0L)
        val run = PersonalCollection(id, subject, provider, sequence, trigger, at, lastSuccessfulStart)
        current = run
        changedAt = at
        record(PersonalCollectionStarted(run))
        return run
    }

    public fun complete(
        profile: PersonalProfile,
        batch: ImportBatch,
        at: Instant,
    ): PersonalCollectionEnded {
        requireAccess(profile, at)
        val run = checkNotNull(current)
        require(batch.collection == run) { "Wrong member, connection or collection attempt" }
        val counts = batch.counts()
        val status = if (counts.review > 0) CollectionStatus.REVIEW_REQUIRED else CollectionStatus.COMPLETED
        val result = PersonalCollectionEnded(run, status, at, counts, batch.coverage(subject.patientId))
        batch.seal(run)
        if (status == CollectionStatus.COMPLETED) lastSuccessfulStart = run.startedAt
        return end(result)
    }

    public fun fail(
        run: PersonalCollection,
        at: Instant,
        reason: Code,
    ): PersonalCollectionEnded = end(PersonalCollectionEnded(run, CollectionStatus.FAILED, at, reason = reason))

    public fun cancel(
        run: PersonalCollection,
        at: Instant,
        reason: Code,
    ): PersonalCollectionEnded = end(PersonalCollectionEnded(run, CollectionStatus.CANCELLED, at, reason = reason))

    public fun revoke(at: Instant) {
        check(status(at) != ConnectionStatus.REVOKED)
        current?.let { cancel(it, at, Code("revoked")) }
        revokedAt = at
        changedAt = at
        record(PersonalConnectionRevoked(id, subject, at))
    }

    private fun end(outcome: PersonalCollectionEnded): PersonalCollectionEnded {
        check(current == outcome.collection) { "Collection is no longer running" }
        current = null
        lastOutcome = outcome
        changedAt = outcome.endedAt
        return record(outcome)
    }
}
