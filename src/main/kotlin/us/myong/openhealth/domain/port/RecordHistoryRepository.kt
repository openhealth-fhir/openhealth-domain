package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.PatientId
import us.myong.openhealth.domain.model.RecordHistory
import us.myong.openhealth.domain.model.RecordLink
import us.myong.openhealth.domain.model.RecordRevision

public interface RecordHistoryRepository {
    public fun find(
        patientId: PatientId,
        record: RecordLink<*>,
    ): RecordHistory?

    public fun append(
        revision: RecordRevision,
        expectedVersion: Long,
    )
}
