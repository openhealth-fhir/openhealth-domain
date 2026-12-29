package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.Namespace
import us.myong.openhealth.domain.model.Practitioner

public interface PractitionerRepository : AggregateRepository<Practitioner> {
    public fun byIdentifier(
        system: Namespace,
        value: String,
    ): List<Versioned<Practitioner>>
}
