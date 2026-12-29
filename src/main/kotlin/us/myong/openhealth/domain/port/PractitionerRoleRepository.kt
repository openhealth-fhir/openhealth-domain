package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.PractitionerId
import us.myong.openhealth.domain.model.PractitionerRole
import java.time.LocalDate

public interface PractitionerRoleRepository : AggregateRepository<PractitionerRole> {
    public fun forPractitioner(
        practitionerId: PractitionerId,
        on: LocalDate,
    ): List<Versioned<PractitionerRole>>
}
