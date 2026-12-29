package us.myong.openhealth.domain.model

public data class ConsentProvision(
    public val decision: ConsentDecision,
    public val actor: RecordLink<*>,
    public val action: Coding,
    public val purpose: Coding,
    public val validity: TimeWindow? = null,
    public val records: ImmutableList<RecordLink<*>> = immutableListOf(),
)
