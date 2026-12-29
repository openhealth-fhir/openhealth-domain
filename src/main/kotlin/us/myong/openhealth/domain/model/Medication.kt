package us.myong.openhealth.domain.model

public typealias MedicationId = Id<Medication>

public class Medication(
    id: MedicationId = MedicationId(),
    public val code: CodeableConcept,
    public val status: MedicationStatus? = null,
    public val identifiers: ImmutableList<Identifier> = immutableListOf(),
    public val form: CodeableConcept? = null,
    public val manufacturer: OrganizationId? = null,
    public val ingredients: ImmutableList<Ingredient> = immutableListOf(),
    public val batch: Batch? = null,
) : AggregateRoot<Medication>(id)
