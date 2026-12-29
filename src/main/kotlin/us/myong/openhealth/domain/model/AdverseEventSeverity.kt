package us.myong.openhealth.domain.model

public enum class AdverseEventSeverity(
    wire: String,
) : BoundCode {
    MILD("mild"),
    MODERATE("moderate"),
    SEVERE("severe"),
    ;

    override val code: Code = Code(wire)

    public fun concept(): CodeableConcept = CodeableConcept(immutableListOf(Coding(code, system)))

    public companion object {
        public val system: Namespace = Namespace("http://terminology.hl7.org/CodeSystem/adverse-event-severity")
    }
}
