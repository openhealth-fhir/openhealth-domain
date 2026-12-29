package us.myong.openhealth.domain.model

public typealias QuestionnaireId = Id<Questionnaire>

public class Questionnaire(
    id: QuestionnaireId = QuestionnaireId(),
    public val publication: Publication,
    public val items: ImmutableList<QuestionItem>,
    public val subjectTypes: ImmutableList<Code> = immutableListOf(),
    public val purpose: String? = null,
    public val effective: ClinicalPeriod? = null,
) : AggregateRoot<Questionnaire>(id) {
    public val subjectResources: ImmutableList<R4ResourceType> = subjectTypes.resourceTypes()

    init {
        require(items.isNotEmpty())
        require(purpose == null || purpose.isNotBlank())
        require(items.distinctBy { it.linkId }.size == items.size)
    }
}
