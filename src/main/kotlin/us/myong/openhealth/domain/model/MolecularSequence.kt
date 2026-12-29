package us.myong.openhealth.domain.model

public typealias MolecularSequenceId = Id<MolecularSequence>

public class MolecularSequence(
    id: MolecularSequenceId = MolecularSequenceId(),
    public val coordinateSystem: CoordinateSystem,
    public val patientId: PatientId? = null,
    public val sample: SpecimenId? = null,
    public val reference: Identifier? = null,
    public val variants: ImmutableList<SequenceVariant> = immutableListOf(),
    public val type: SequenceType? = null,
) : AggregateRoot<MolecularSequence>(id) {
    init {
        require(coordinateSystem != CoordinateSystem.ONE_BASED || variants.all { it.start > 0 })
    }
}
