package us.myong.openhealth.domain.model

import java.time.Instant

public data class PatientDeactivated(
    public val patientId: PatientId,
    public val occurredAt: Instant,
) : DomainEvent<Patient> {
    override val aggregateId: PatientId get() = patientId
}
