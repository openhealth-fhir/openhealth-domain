package us.myong.openhealth.domain.service

import us.myong.openhealth.domain.model.CodeableConcept
import us.myong.openhealth.domain.model.Coding
import us.myong.openhealth.domain.model.PatientId
import us.myong.openhealth.domain.model.RecordLink
import java.time.OffsetDateTime

public data class ChartRead(
    public val patientId: PatientId,
    public val actor: RecordLink<*>,
    public val audience: ChartAudience,
    public val action: Coding,
    public val purpose: Coding,
    public val at: OffsetDateTime,
    public val scope: CodeableConcept,
)
