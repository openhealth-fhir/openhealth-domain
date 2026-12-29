package us.myong.openhealth.domain.model

public sealed interface SupplyItem {
    public data class Kind(
        public val code: CodeableConcept,
    ) : SupplyItem

    public data class Product(
        public val record: RecordLink<*>,
    ) : SupplyItem
}
