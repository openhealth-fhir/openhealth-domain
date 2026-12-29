package us.myong.openhealth.domain.model

public data class RecordVersion(
    public val record: RecordLink<*>,
    public val version: Long,
) {
    init {
        require(version > 0)
    }

    internal fun requirePatient(patientId: PatientId) {
        if (record.type == Patient::class) require(record == RecordLink(Patient::class, patientId))
    }
}
