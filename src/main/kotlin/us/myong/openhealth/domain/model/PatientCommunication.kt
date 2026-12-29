package us.myong.openhealth.domain.model

public data class PatientCommunication(
    public val language: CodeableConcept,
    public val preferred: Boolean? = null,
)
