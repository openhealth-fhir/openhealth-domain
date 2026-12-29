package us.myong.openhealth.domain.model

public sealed interface ParameterValue {
    public data class Text(
        public val text: String,
    ) : ParameterValue {
        init {
            require(text.isNotBlank())
        }
    }

    public data class Concept(
        public val concept: CodeableConcept,
    ) : ParameterValue

    public data class Resource(
        public val link: RecordLink<*>,
    ) : ParameterValue

    public data class Flag(
        public val value: Boolean,
    ) : ParameterValue

    public data class Amount(
        public val amount: Quantity,
    ) : ParameterValue

    public data class Parts(
        public val values: ImmutableList<OperationParameter>,
    ) : ParameterValue {
        init {
            require(values.isNotEmpty())
        }
    }
}
