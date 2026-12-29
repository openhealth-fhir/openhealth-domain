package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

public data class PatientDischarged(
    public val patientId: PatientId,
    public val encounterId: EncounterId,
    public val whenDischarged: OffsetDateTime,
    public val disposition: CodeableConcept,
)
