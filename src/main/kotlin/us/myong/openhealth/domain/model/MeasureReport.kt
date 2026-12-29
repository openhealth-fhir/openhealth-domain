package us.myong.openhealth.domain.model

public typealias MeasureReportId = Id<MeasureReport>

public class MeasureReport(
    id: MeasureReportId = MeasureReportId(),
    public val status: MeasureReportStatus,
    public val type: MeasureReportType,
    public val measure: Canonical,
    public val period: ClinicalPeriod,
    public val subject: RecordLink<*>? = null,
    public val date: ClinicalTime? = null,
    public val reporter: CareProvider? = null,
    public val populations: ImmutableList<PopulationCount> = immutableListOf(),
    public val score: Quantity? = null,
    public val evaluated: ImmutableList<RecordLink<*>> = immutableListOf(),
    public val improvement: ImprovementNotation? = null,
) : AggregateRoot<MeasureReport>(id) {
    init {
        require(type != MeasureReportType.INDIVIDUAL || subject != null)
    }
}
