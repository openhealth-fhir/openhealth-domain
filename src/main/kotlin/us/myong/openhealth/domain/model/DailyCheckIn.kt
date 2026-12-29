package us.myong.openhealth.domain.model

import java.time.LocalDate

public typealias DailyCheckInId = Id<DailyCheckIn>

/** A member may check in before linking a chart. The entry date has no invented measurement time. */
public class DailyCheckIn(
    id: DailyCheckInId = DailyCheckInId(),
    profile: PersonalProfile,
    public val date: LocalDate,
    entry: DailyEntry,
) : AggregateRoot<DailyCheckIn>(id) {
    public val memberId: MemberId = profile.memberId
    public var entry: DailyEntry = entry
        private set

    init {
        check(profile.active)
    }

    public fun amend(
        profile: PersonalProfile,
        replacement: DailyEntry,
    ) {
        profile.requireMember(memberId)
        entry = replacement
    }

    public fun weightObservation(
        profile: PersonalProfile,
        observationId: ObservationId = ObservationId(),
        term: CodeableConcept = LoincTerm.L29463_7.concept(),
    ): Observation {
        profile.requireMember(memberId)
        val weight = BodyMeasurement(BodyMetric.WEIGHT, checkNotNull(entry.weightKg))
        return Observation(
            observationId,
            profile.subject().patientId,
            term,
            ObservationStatus.PRELIMINARY,
            ObservationResult.Measured(weight.quantity),
            effective = ClinicalTime.On(ClinicalDate(date.year, date.monthValue, date.dayOfMonth)),
        )
    }
}
