package us.myong.openhealth.domain.model

public typealias ResearchStudyId = Id<ResearchStudy>

public class ResearchStudy(
    id: ResearchStudyId = ResearchStudyId(),
    public val status: StudyStatus,
    public val title: String,
    public val sponsor: OrganizationId? = null,
    public val investigator: CareProvider? = null,
    public val period: ClinicalPeriod? = null,
    public val conditions: ImmutableList<CodeableConcept> = immutableListOf(),
    public val sites: ImmutableList<LocationId> = immutableListOf(),
    public val protocols: ImmutableList<Canonical> = immutableListOf(),
    public val arms: ImmutableList<Code> = immutableListOf(),
) : AggregateRoot<ResearchStudy>(id) {
    init {
        require(title.isNotBlank())
    }
}
