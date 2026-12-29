package us.myong.openhealth.domain.model

public sealed interface MedicationChoice {
    public data class Coded(
        public val concept: CodeableConcept,
    ) : MedicationChoice

    public data class Product(
        public val id: MedicationId,
    ) : MedicationChoice
}
