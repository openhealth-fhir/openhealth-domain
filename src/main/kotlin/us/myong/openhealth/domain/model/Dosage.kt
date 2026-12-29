package us.myong.openhealth.domain.model

public data class Dosage(
    public val instructions: String? = null,
    public val dose: Dose? = null,
    public val schedule: Schedule? = null,
    public val route: CodeableConcept? = null,
    public val site: CodeableConcept? = null,
    public val method: CodeableConcept? = null,
    public val asNeeded: AsNeeded? = null,
    public val maximumPerAdministration: Quantity? = null,
    public val sequence: Int? = null,
) {
    init {
        require(instructions == null || instructions.isNotBlank())
        require(instructions != null || dose != null || schedule != null || asNeeded != null || route != null)
        require(sequence == null || sequence > 0)
        maximumPerAdministration?.requirePositiveAmount()
    }
}
