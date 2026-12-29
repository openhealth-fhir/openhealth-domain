package us.myong.openhealth.domain.model

public typealias ConsentId = Id<Consent>

public class Consent(
    id: ConsentId = ConsentId(),
    public val patientId: PatientId,
    status: ConsentStatus,
    public val scope: CodeableConcept,
    public val categories: ImmutableList<CodeableConcept>,
    public val signedAt: ClinicalTime? = null,
    public val performers: ImmutableList<RecordLink<*>> = immutableListOf(),
    public val source: DocumentReferenceId? = null,
    public val provisions: ImmutableList<ConsentProvision> = immutableListOf(),
) : AggregateRoot<Consent>(id) {
    init {
        require(categories.isNotEmpty())
    }

    public var status: ConsentStatus = status
        private set

    public fun revoke() {
        check(status == ConsentStatus.ACTIVE)
        status = ConsentStatus.INACTIVE
    }
}
