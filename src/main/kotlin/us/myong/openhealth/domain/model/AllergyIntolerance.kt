package us.myong.openhealth.domain.model

public typealias AllergyIntoleranceId = Id<AllergyIntolerance>

public class AllergyIntolerance(
    id: AllergyIntoleranceId = AllergyIntoleranceId(),
    public val patientId: PatientId,
    public val code: CodeableConcept,
    public val status: AllergyStatus?,
    public val verification: AllergyVerification? = null,
    public val type: SensitivityType? = null,
    public val categories: ImmutableList<AllergenCategory> = immutableListOf(),
    public val criticality: Criticality? = null,
    public val encounterId: EncounterId? = null,
    public val onset: ClinicalTime? = null,
    public val recordedAt: ClinicalTime? = null,
    public val recorder: CareProvider? = null,
    reactions: ImmutableList<Reaction> = immutableListOf(),
) : AggregateRoot<AllergyIntolerance>(id) {
    init {
        require((status == null) == (verification == AllergyVerification.ENTERED_IN_ERROR))
    }

    public var reactions: ImmutableList<Reaction> = reactions
        private set

    public fun recordReaction(reaction: Reaction) {
        check(verification != AllergyVerification.ENTERED_IN_ERROR && verification != AllergyVerification.REFUTED)
        reactions = ImmutableList(reactions + reaction)
    }
}
