package us.myong.openhealth.domain.model

public data class StudyCharacteristic(
    public val definition: Canonical,
    public val exclude: Boolean? = null,
    public val time: ClinicalTiming? = null,
)
