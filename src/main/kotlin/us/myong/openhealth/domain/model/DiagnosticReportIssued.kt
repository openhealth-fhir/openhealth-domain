package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

public data class DiagnosticReportIssued(
    public val reportId: DiagnosticReportId,
    public val patientId: PatientId,
    public val issuedAt: OffsetDateTime,
) : DomainEvent<DiagnosticReport> {
    override val aggregateId: DiagnosticReportId get() = reportId
}
