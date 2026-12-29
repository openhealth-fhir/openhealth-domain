package us.myong.openhealth.domain.model

public typealias StructureDefinitionId = Id<StructureDefinition>

public class StructureDefinition(
    id: StructureDefinitionId = StructureDefinitionId(),
    public val publication: Publication,
    public val kind: StructureKind,
    public val abstractType: Boolean,
    public val type: Code,
    public val base: Canonical? = null,
    public val elements: ImmutableList<ElementConstraint> = immutableListOf(),
    public val derivation: TypeDerivation? = null,
    public val fhirVersion: R4Version? = null,
) : AggregateRoot<StructureDefinition>(id) {
    init {
        require(base != publication.canonical)
        if (derivation == TypeDerivation.SPECIALIZATION) require(elements.distinctBy { it.path }.size == elements.size)
    }
}
