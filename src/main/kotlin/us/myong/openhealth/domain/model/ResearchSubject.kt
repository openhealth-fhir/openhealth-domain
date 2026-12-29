package us.myong.openhealth.domain.model

public typealias ResearchSubjectId = Id<ResearchSubject>

public class ResearchSubject(
    id: ResearchSubjectId = ResearchSubjectId(),
    public val status: SubjectStatus,
    public val study: ResearchStudyId,
    public val participant: PatientId,
    public val period: ClinicalPeriod? = null,
    public val assignedArm: Code? = null,
    public val actualArm: Code? = null,
    public val consent: ConsentId? = null,
) : AggregateRoot<ResearchSubject>(id)
