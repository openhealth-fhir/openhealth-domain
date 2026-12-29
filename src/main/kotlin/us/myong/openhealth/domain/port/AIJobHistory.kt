package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.AIAnalysisJob
import us.myong.openhealth.domain.model.PatientId

/** Read-only history, newest first with an ascending ID tie-breaker. */
public fun interface AIJobHistory {
    public fun forPatient(
        patientId: PatientId,
        request: PageRequest,
    ): PageResult<Versioned<AIAnalysisJob>>
}
