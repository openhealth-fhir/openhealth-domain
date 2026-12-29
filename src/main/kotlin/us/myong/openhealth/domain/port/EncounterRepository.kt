package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.Encounter
import us.myong.openhealth.domain.model.PatientId

public interface EncounterRepository : AggregateRepository<Encounter> {
    public fun forPatient(patientId: PatientId): List<Versioned<Encounter>>
}
