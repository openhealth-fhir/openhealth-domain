package us.myong.openhealth.domain.model

public typealias MedicinalProductPackagedId = Id<MedicinalProductPackaged>

public class MedicinalProductPackaged(
    id: MedicinalProductPackagedId = MedicinalProductPackagedId(),
    public val items: ImmutableList<PackagedItem>,
    public val products: ImmutableList<MedicinalProductId> = immutableListOf(),
    public val description: String? = null,
    public val manufacturers: ImmutableList<OrganizationId> = immutableListOf(),
    public val batch: Batch? = null,
) : AggregateRoot<MedicinalProductPackaged>(id) {
    init {
        require(items.isNotEmpty())
        require(description == null || description.isNotBlank())
    }
}
