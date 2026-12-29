package us.myong.openhealth.domain.model

public typealias BodyCompositionId = Id<BodyComposition>

public class BodyComposition(
    id: BodyCompositionId = BodyCompositionId(),
    override val source: MeasurementSource,
    public val measurements: ImmutableList<BodyMeasurement>,
    public val targets: BodyCompositionTargets? = null,
) : AggregateRoot<BodyComposition>(id),
    HealthRecord {
    init {
        require(measurements.isNotEmpty() || targets != null)
        require(measurements.distinctBy { it.metric to it.region }.size == measurements.size)
    }

    /** The caller supplies verified terms including laterality for each regional measurement. */
    public fun panel(
        id: ObservationId = ObservationId(),
        code: CodeableConcept,
        term: (BodyMetric, BodyRegion?) -> CodeableConcept,
    ): Observation {
        check(measurements.isNotEmpty())
        val parts =
            measurements.map {
                ObservationComponent(term(it.metric, it.region), ObservationResult.Measured(it.quantity))
            }
        require(parts.distinctBy { it.code }.size == parts.size) { "Ambiguous body measurement terms" }
        return Observation(
            id,
            source.patientId,
            code,
            ObservationStatus.PRELIMINARY,
            components = ImmutableList(parts),
            measurement = source,
        )
    }
}
