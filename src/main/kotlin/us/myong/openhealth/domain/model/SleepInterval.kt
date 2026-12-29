package us.myong.openhealth.domain.model

public data class SleepInterval(
    public val window: TimeWindow,
    public val stage: SleepStage,
)
