package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.DailyCheckIn
import us.myong.openhealth.domain.model.MemberId
import java.time.LocalDate

/** Updating an existing member/day must use its current version. */
public interface DailyCheckInRepository : AggregateRepository<DailyCheckIn> {
    public fun on(
        memberId: MemberId,
        date: LocalDate,
    ): Versioned<DailyCheckIn>?
}
