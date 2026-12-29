package us.myong.openhealth.domain.model

import java.time.LocalDate
import java.time.OffsetDateTime
import kotlin.reflect.KClass

/** An original sample retains its offset. Daily summaries have a separate identity. */
public data class MeasurementSource(
    public val provider: Namespace,
    public val patientId: PatientId,
    public val start: OffsetDateTime,
    public val end: OffsetDateTime? = null,
    public val deviceId: DeviceId? = null,
    public val sampleId: String? = null,
) {
    init {
        require(end == null || !end.isBefore(start))
        require(sampleId == null || sampleId.isNotBlank())
    }

    public val localDate: LocalDate get() = start.toLocalDate()

    public val timing: ClinicalTiming
        get() =
            if (end == null) ClinicalTime.At(start) else ClinicalPeriod(ClinicalTime.At(start), ClinicalTime.At(end))

    public fun window(): TimeWindow = TimeWindow(start, requireNotNull(end))

    public fun key(
        metric: Code,
        type: KClass<*> = Observation::class,
        system: Namespace? = null,
    ): SourceRecordKey =
        SourceRecordKey(
            provider,
            type,
            sampleId ?: start.toInstant().toString(),
            patientId,
            MeasurementChannel(metric, deviceId, sampleId != null, system),
        )
}
