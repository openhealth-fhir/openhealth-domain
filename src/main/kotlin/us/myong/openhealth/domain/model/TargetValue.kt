package us.myong.openhealth.domain.model

public sealed interface TargetValue {
    public data class Amount(
        public val quantity: Quantity,
    ) : TargetValue

    public data class Range(
        public val range: QuantityRange,
    ) : TargetValue

    public data class Concept(
        public val concept: CodeableConcept,
    ) : TargetValue

    public data class Flag(
        public val value: Boolean,
    ) : TargetValue

    public data class Count(
        public val number: Int,
    ) : TargetValue

    public data class Proportion(
        public val ratio: Ratio,
    ) : TargetValue

    public data class Text(
        public val value: String,
    ) : TargetValue {
        init {
            require(value.isNotBlank())
        }
    }
}
