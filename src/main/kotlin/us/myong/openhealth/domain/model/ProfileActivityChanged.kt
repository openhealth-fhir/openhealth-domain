package us.myong.openhealth.domain.model

import java.time.Instant

public data class ProfileActivityChanged(
    override val aggregateId: PersonalProfileId,
    public val active: Boolean,
    public val occurredAt: Instant,
) : DomainEvent<PersonalProfile>
