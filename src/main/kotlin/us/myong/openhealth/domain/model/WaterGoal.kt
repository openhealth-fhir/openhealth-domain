package us.myong.openhealth.domain.model

import java.time.LocalDate

public data class WaterGoal(
    public val effective: LocalDate,
    public val dailyMl: Int,
) {
    init {
        require(dailyMl > 0)
    }
}
