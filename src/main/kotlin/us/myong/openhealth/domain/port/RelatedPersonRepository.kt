package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.PatientId
import us.myong.openhealth.domain.model.RelatedPerson
import java.time.LocalDate

public interface RelatedPersonRepository : AggregateRepository<RelatedPerson> {
    public fun forPatient(
        patientId: PatientId,
        on: LocalDate,
    ): List<Versioned<RelatedPerson>>
}
