package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.DiagnosticReport
import us.myong.openhealth.domain.model.ImagingStudyId
import us.myong.openhealth.domain.model.PatientId

public interface DiagnosticReportRepository : AggregateRepository<DiagnosticReport> {
    public fun forStudy(
        patientId: PatientId,
        studyId: ImagingStudyId,
    ): List<Versioned<DiagnosticReport>>

    public fun forStudy(
        patientId: PatientId,
        studyId: ImagingStudyId,
        request: PageRequest,
    ): PageResult<Versioned<DiagnosticReport>> = forStudy(patientId, studyId).page(request)
}
