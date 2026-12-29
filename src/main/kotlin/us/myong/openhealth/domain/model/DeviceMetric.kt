package us.myong.openhealth.domain.model

public typealias DeviceMetricId = Id<DeviceMetric>

public class DeviceMetric(
    id: DeviceMetricId = DeviceMetricId(),
    public val type: CodeableConcept,
    public val category: MetricCategory,
    public val unit: MeasurementUnit? = null,
    public val device: DeviceId? = null,
    public val source: DeviceId? = null,
    public val measurement: Schedule? = null,
    public val calibration: ClinicalTime? = null,
    public val color: MetricColor? = null,
    public val operationalStatus: MetricOperationalStatus? = null,
) : AggregateRoot<DeviceMetric>(id)
