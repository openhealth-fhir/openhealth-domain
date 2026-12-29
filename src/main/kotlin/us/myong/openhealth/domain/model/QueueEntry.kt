package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

public data class QueueEntry(
    public val encounterId: EncounterId,
    public val patientId: PatientId,
    public val arrived: OffsetDateTime,
    public val status: QueueStatus,
    public val calledAt: OffsetDateTime? = null,
    public val attending: PractitionerRoleId? = null,
) {
    init {
        require((calledAt == null) == (attending == null))
        require(calledAt == null || !calledAt.isBefore(arrived))
        if (status == QueueStatus.WAITING) require(calledAt == null)
        if (status == QueueStatus.CALLED || status == QueueStatus.SEEN) require(calledAt != null)
    }
}
