package us.myong.openhealth.domain.model

public data class ProcedurePerformer(
    public val actor: CareProvider,
    public val function: CodeableConcept? = null,
)
