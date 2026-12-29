package us.myong.openhealth.domain.model

public typealias CoverageId = Id<Coverage>

public class Coverage(
    id: CoverageId = CoverageId(),
    public val beneficiary: PatientId,
    public val status: CoverageStatus,
    public val payors: ImmutableList<Payor>,
    public val identifiers: ImmutableList<Identifier> = immutableListOf(),
    public val type: CodeableConcept? = null,
    public val subscriberId: String? = null,
    public val relationship: CodeableConcept? = null,
    public val period: ClinicalPeriod? = null,
    public val classes: ImmutableList<CoverageClass> = immutableListOf(),
    public val order: Int? = null,
) : AggregateRoot<Coverage>(id) {
    init {
        require(payors.isNotEmpty())
        require(subscriberId == null || subscriberId.isNotBlank())
        require(order == null || order > 0)
    }
}
