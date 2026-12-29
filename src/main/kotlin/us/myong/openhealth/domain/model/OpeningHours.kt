package us.myong.openhealth.domain.model

import java.time.DayOfWeek
import java.time.LocalTime

public data class OpeningHours(
    public val days: ImmutableList<DayOfWeek>,
    public val opens: LocalTime,
    public val closes: LocalTime,
) {
    init {
        require(days.isNotEmpty() && days.distinct().size == days.size)
        require(opens < closes)
    }
}
