package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.PatientId
import us.myong.openhealth.domain.model.PersonalProfile

/** Enforce unique non-null patient links across profiles, including inactive members. */
public interface PersonalProfileRepository : AggregateRepository<PersonalProfile> {
    public fun forPatient(patientId: PatientId): Versioned<PersonalProfile>?
}
