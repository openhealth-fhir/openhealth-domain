package us.myong.openhealth.domain.model

public enum class SupplyItemType(
    wire: String,
) : BoundCode {
    MEDICATION("medication"),
    DEVICE("device"),
    ;

    override val code: Code = Code(wire)

    public fun concept(): CodeableConcept = CodeableConcept(immutableListOf(Coding(code, system)))

    public companion object {
        public val system: Namespace = Namespace("http://terminology.hl7.org/CodeSystem/supply-item-type")
    }
}
