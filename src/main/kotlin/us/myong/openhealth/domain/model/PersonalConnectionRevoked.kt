package us.myong.openhealth.domain.model

import java.time.Instant

public data class PersonalConnectionRevoked(
    override val aggregateId: PersonalConnectionId,
    public val subject: PersonalSubject,
    public val at: Instant,
) : DomainEvent<PersonalConnection>
