package us.myong.openhealth.domain.model

public sealed interface AsNeeded {
    public data class Required(
        public val value: Boolean,
    ) : AsNeeded

    public data class ForCondition(
        public val reason: CodeableConcept,
    ) : AsNeeded
}
