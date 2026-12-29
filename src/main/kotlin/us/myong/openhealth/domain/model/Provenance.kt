package us.myong.openhealth.domain.model

import java.time.Instant

public typealias ProvenanceId = Id<Provenance>

public class Provenance(
    id: ProvenanceId = ProvenanceId(),
    public val targets: ImmutableList<RecordVersion>,
    public val recorded: Instant,
    public val agents: ImmutableList<ProvenanceAgent>,
    public val occurred: ClinicalTiming? = null,
    public val activity: CodeableConcept? = null,
    public val entities: ImmutableList<ProvenanceEntity> = immutableListOf(),
    public val policies: ImmutableList<Namespace> = immutableListOf(),
) : AggregateRoot<Provenance>(id) {
    init {
        require(targets.isNotEmpty())
        require(agents.isNotEmpty())
        require(targets.distinct().size == targets.size)
    }
}
