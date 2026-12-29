package us.myong.openhealth.domain.model

public enum class AdverseEventOutcome(
    wire: String,
) : BoundCode {
    RESOLVED("resolved"),
    RECOVERING("recovering"),
    ONGOING("ongoing"),
    RESOLVED_WITH_SEQUELAE("resolvedWithSequelae"),
    FATAL("fatal"),
    UNKNOWN("unknown"),
    ;

    override val code: Code = Code(wire)

    public fun concept(): CodeableConcept = CodeableConcept(immutableListOf(Coding(code, system)))

    public companion object {
        public val system: Namespace = Namespace("http://terminology.hl7.org/CodeSystem/adverse-event-outcome")
    }
}
