package us.myong.openhealth.domain.model

import java.time.LocalDate

/** Shared provenance and calendar policy for measurements, sleep, exercise and intake. */
public sealed interface HealthRecord {
    public val source: MeasurementSource

    public val activityDate: LocalDate get() = source.localDate

    public val sourceKey: SourceRecordKey
        get() =
            when (this) {
                is BodyComposition -> source.key(Code("body-composition"), BodyComposition::class)
                is SleepSession -> source.key(Code("sleep"), SleepSession::class)
                is WorkoutSession -> source.key(Code("workout"), WorkoutSession::class)
                is NutritionIntake -> source.key(Code("intake"), NutritionIntake::class)
                is ActivitySample -> source.key(metric.code, ActivitySample::class)
            }
}
