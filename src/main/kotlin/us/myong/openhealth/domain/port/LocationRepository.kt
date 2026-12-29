package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.Location
import us.myong.openhealth.domain.model.OrganizationId

public interface LocationRepository : AggregateRepository<Location> {
    public fun forOrganization(id: OrganizationId): List<Versioned<Location>>
}
