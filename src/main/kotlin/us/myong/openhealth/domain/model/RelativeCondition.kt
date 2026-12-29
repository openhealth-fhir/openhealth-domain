package us.myong.openhealth.domain.model

public data class RelativeCondition(
    public val code: CodeableConcept,
    public val onset: ClinicalTiming? = null,
    public val outcome: CodeableConcept? = null,
    public val contributedToDeath: Boolean? = null,
)
