package us.myong.openhealth.domain.model

public typealias CompositionId = Id<Composition>

public class Composition(
    id: CompositionId = CompositionId(),
    public val status: CompositionStatus,
    public val type: CodeableConcept,
    public val date: ClinicalTime,
    public val authors: ImmutableList<RecordLink<*>>,
    public val title: String,
    public val patientId: PatientId? = null,
    public val encounterId: EncounterId? = null,
    public val custodian: OrganizationId? = null,
    public val sections: ImmutableList<DocumentSection> = immutableListOf(),
    public val attesters: ImmutableList<CareProvider> = immutableListOf(),
    public val confidentiality: Confidentiality? = null,
) : AggregateRoot<Composition>(id) {
    init {
        require(authors.isNotEmpty())
        require(title.isNotBlank())
    }
}
