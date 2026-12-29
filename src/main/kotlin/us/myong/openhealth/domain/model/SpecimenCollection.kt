package us.myong.openhealth.domain.model

public data class SpecimenCollection(
    public val collected: ClinicalTiming,
    public val collector: CareProvider? = null,
    public val bodySite: CodeableConcept? = null,
    public val method: CodeableConcept? = null,
    public val quantity: Quantity? = null,
) {
    init {
        quantity?.requirePositiveAmount()
    }
}
