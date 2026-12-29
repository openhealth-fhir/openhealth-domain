package us.myong.openhealth.domain.model

public typealias SpecimenDefinitionId = Id<SpecimenDefinition>

public class SpecimenDefinition(
    id: SpecimenDefinitionId = SpecimenDefinitionId(),
    public val type: CodeableConcept,
    public val preparation: ImmutableList<CodeableConcept> = immutableListOf(),
    public val collection: ImmutableList<CodeableConcept> = immutableListOf(),
    public val containers: ImmutableList<SpecimenContainer> = immutableListOf(),
) : AggregateRoot<SpecimenDefinition>(id)
