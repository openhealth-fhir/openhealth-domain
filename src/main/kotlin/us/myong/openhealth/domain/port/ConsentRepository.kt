package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.Consent
import us.myong.openhealth.domain.model.PatientId
import java.time.Instant

public interface ConsentRepository : AggregateRepository<Consent> {
    public fun activeFor(
        patientId: PatientId,
        at: Instant,
    ): List<Consent>
}
