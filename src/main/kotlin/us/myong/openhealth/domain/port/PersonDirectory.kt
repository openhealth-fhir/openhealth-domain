package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.Namespace
import us.myong.openhealth.domain.model.Person
import us.myong.openhealth.domain.model.RecordLink

/** Return every candidate. An identifier match never authorizes a merge or a profile update. */
public interface PersonDirectory : AggregateRepository<Person> {
    public fun byIdentifier(
        system: Namespace,
        value: String,
    ): List<Versioned<Person>>

    public fun linkedTo(role: RecordLink<*>): List<Versioned<Person>>
}
