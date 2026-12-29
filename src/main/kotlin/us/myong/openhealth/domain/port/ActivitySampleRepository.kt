package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.ActivitySample
import us.myong.openhealth.domain.model.PatientId
import java.time.LocalDate

public interface ActivitySampleRepository : AggregateRepository<ActivitySample> {
    public fun on(
        patientId: PatientId,
        date: LocalDate,
    ): List<Versioned<ActivitySample>>

    public fun on(
        patientId: PatientId,
        date: LocalDate,
        request: PageRequest,
    ): PageResult<Versioned<ActivitySample>> = on(patientId, date).page(request)
}
