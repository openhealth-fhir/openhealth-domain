package us.myong.openhealth.domain.model

import java.time.LocalTime

/** null means no result supplied. An explicit reason for absence is a result in its own right. */
public sealed interface ObservationResult {
    public data class Absent(
        public val reason: CodeableConcept,
    ) : ObservationResult

    public data class Measured(
        public val quantity: Quantity,
    ) : ObservationResult

    public data class Coded(
        public val concept: CodeableConcept,
    ) : ObservationResult

    public data class Text(
        public val value: String,
    ) : ObservationResult {
        init {
            require(value.isNotBlank())
        }
    }

    public data class Flag(
        public val value: Boolean,
    ) : ObservationResult

    public data class Count(
        public val value: Int,
    ) : ObservationResult

    public data class Range(
        public val range: QuantityRange,
    ) : ObservationResult

    public data class Proportion(
        public val ratio: Ratio,
    ) : ObservationResult

    public data class TimeOfDay(
        public val time: LocalTime,
    ) : ObservationResult

    public data class Timed(
        public val time: ClinicalTiming,
    ) : ObservationResult

    public data class Sampled(
        public val data: SampledData,
    ) : ObservationResult
}
