package us.myong.openhealth.domain.model

public typealias ContractId = Id<Contract>

public class Contract(
    id: ContractId = ContractId(),
    public val status: ContractStatus,
    public val parties: ImmutableList<RecordLink<*>>,
    public val terms: ImmutableList<CodeableConcept>,
    public val issued: ClinicalTime? = null,
    public val applies: ClinicalPeriod? = null,
    public val source: DocumentReferenceId? = null,
    public val legallyBinding: Attachment? = null,
) : AggregateRoot<Contract>(id) {
    init {
        require(parties.isNotEmpty())
        require(terms.isNotEmpty())
    }
}
