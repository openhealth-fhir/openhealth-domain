package us.myong.openhealth.domain.model

public data class EncounterParticipant(
    public val individual: CareProvider,
    public val roles: ImmutableList<CodeableConcept> = immutableListOf(),
    public val period: ClinicalPeriod? = null,
)
