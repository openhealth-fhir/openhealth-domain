package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.PersonalCollectionEnded
import us.myong.openhealth.domain.model.PersonalConnection
import us.myong.openhealth.domain.model.PersonalProvider
import us.myong.openhealth.domain.model.PersonalSubject

/** Store one connection per patient and provider, and one outcome per collection sequence. */
public interface PersonalConnectionRepository : AggregateRepository<PersonalConnection> {
    public fun forProvider(
        subject: PersonalSubject,
        provider: PersonalProvider,
    ): Versioned<PersonalConnection>?

    public fun history(
        subject: PersonalSubject,
        provider: PersonalProvider,
        afterSequence: Long,
        limit: Int,
    ): List<PersonalCollectionEnded>
}
