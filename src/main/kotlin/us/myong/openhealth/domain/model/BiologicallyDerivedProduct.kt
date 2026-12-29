package us.myong.openhealth.domain.model

public typealias BiologicallyDerivedProductId = Id<BiologicallyDerivedProduct>

public class BiologicallyDerivedProduct(
    id: BiologicallyDerivedProductId = BiologicallyDerivedProductId(),
    public val category: ProductCategory,
    public val code: CodeableConcept,
    public val source: RecordLink<*>,
    public val collected: ClinicalTiming? = null,
    public val quantity: Int? = null,
    public val available: Boolean? = null,
    public val parents: ImmutableList<BiologicallyDerivedProductId> = immutableListOf(),
    public val storage: QuantityRange? = null,
) : AggregateRoot<BiologicallyDerivedProduct>(id) {
    public val status: ProductStatus? =
        when (available) {
            true -> ProductStatus.AVAILABLE
            false -> ProductStatus.UNAVAILABLE
            null -> null
        }

    init {
        require(quantity == null || quantity > 0)
        require(id !in parents)
    }
}
