package us.myong.openhealth.domain.model

public data class ImportItem(
    public val key: SourceRecordKey,
    public val fingerprint: String,
    public val decision: ImportDecision,
    public val measurement: MeasurementSource? = null,
) {
    init {
        require(fingerprint.isNotBlank())
        require(decision == ImportDecision.REVIEW_REQUIRED || key.requiresPatient == (key.patientId != null))
        if (measurement != null) {
            val channel = requireNotNull(key.channel)
            require(measurement.key(channel.metric, key.type, channel.system) == key)
        }
    }
}
