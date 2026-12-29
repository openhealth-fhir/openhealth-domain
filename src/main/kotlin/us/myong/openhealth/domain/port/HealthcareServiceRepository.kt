package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.HealthcareService
import us.myong.openhealth.domain.model.LocationId

public interface HealthcareServiceRepository : AggregateRepository<HealthcareService> {
    public fun atLocation(id: LocationId): List<Versioned<HealthcareService>>
}
