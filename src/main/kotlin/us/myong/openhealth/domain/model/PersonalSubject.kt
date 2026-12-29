package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

/** The member is the local owner. Only verified patients can receive imported clinical records. */
public data class PersonalSubject(
    public val memberId: MemberId,
    public val patientId: PatientId,
) {
    internal fun manualSample(
        at: OffsetDateTime,
        id: String,
    ): MeasurementSource = MeasurementSource(Namespace("urn:openhealth:manual"), patientId, at, sampleId = id)
}
