package us.myong.openhealth.domain.model

public typealias MeasureId = Id<Measure>

public class Measure(
    id: MeasureId = MeasureId(),
    public val publication: Publication,
    public val scoring: CodeableConcept,
    public val populations: ImmutableList<MeasurePopulation>,
    public val libraries: ImmutableList<Canonical> = immutableListOf(),
    public val effectivePeriod: ClinicalPeriod? = null,
    public val improvement: ImprovementNotation? = null,
) : AggregateRoot<Measure>(id) {
    init {
        require(populations.isNotEmpty())
    }
}
