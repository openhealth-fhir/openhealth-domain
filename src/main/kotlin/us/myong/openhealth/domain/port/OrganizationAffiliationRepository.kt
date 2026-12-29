package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.OrganizationAffiliation
import us.myong.openhealth.domain.model.OrganizationId

public interface OrganizationAffiliationRepository : AggregateRepository<OrganizationAffiliation> {
    public fun forOrganization(id: OrganizationId): List<Versioned<OrganizationAffiliation>>
}
