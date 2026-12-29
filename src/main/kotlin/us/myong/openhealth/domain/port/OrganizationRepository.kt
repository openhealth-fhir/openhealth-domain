package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.Identifier
import us.myong.openhealth.domain.model.Organization
import us.myong.openhealth.domain.model.OrganizationId

public interface OrganizationRepository : AggregateRepository<Organization> {
    public fun byYkiho(identifier: Identifier): List<Versioned<Organization>>

    public fun children(parent: OrganizationId): List<Versioned<Organization>>
}
