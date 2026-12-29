package us.myong.openhealth.domain.model

public data class Mitigation(
    public val action: CodeableConcept,
    public val author: CareProvider,
    public val date: ClinicalTime,
)
