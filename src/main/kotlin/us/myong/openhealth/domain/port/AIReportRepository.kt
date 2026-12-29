package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.AIInsightReport
import us.myong.openhealth.domain.model.PatientId

public interface AIReportRepository : AggregateRepository<AIInsightReport> {
    public fun findByPatient(patientId: PatientId): List<Versioned<AIInsightReport>>

    public fun findByPatient(
        patientId: PatientId,
        request: PageRequest,
    ): PageResult<Versioned<AIInsightReport>> = findByPatient(patientId).page(request)
}
