package us.myong.openhealth.domain.model

public data class MeasurementChannel(
    public val metric: Code,
    public val deviceId: DeviceId?,
    public val identifiedBySource: Boolean,
    public val system: Namespace? = null,
)
