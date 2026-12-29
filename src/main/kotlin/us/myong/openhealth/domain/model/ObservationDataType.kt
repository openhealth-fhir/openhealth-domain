package us.myong.openhealth.domain.model

public enum class ObservationDataType(
    wire: String,
) : BoundCode {
    QUANTITY("Quantity"),
    CODEABLE_CONCEPT("CodeableConcept"),
    STRING("string"),
    BOOLEAN("boolean"),
    INTEGER("integer"),
    RANGE("Range"),
    RATIO("Ratio"),
    SAMPLED_DATA("SampledData"),
    TIME("time"),
    DATE_TIME("dateTime"),
    PERIOD("Period"),
    ;

    override val code: Code = Code(wire)
}
