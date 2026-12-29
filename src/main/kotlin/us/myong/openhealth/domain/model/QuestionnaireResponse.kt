package us.myong.openhealth.domain.model

public typealias QuestionnaireResponseId = Id<QuestionnaireResponse>

public class QuestionnaireResponse(
    id: QuestionnaireResponseId = QuestionnaireResponseId(),
    public val questionnaire: Canonical,
    status: ResponseStatus,
    public val patientId: PatientId,
    public val author: RecordLink<*>? = null,
    public val authored: ClinicalTime? = null,
    public val encounterId: EncounterId? = null,
    answers: ImmutableList<QuestionAnswer> = immutableListOf(),
) : AggregateRoot<QuestionnaireResponse>(id) {
    public var status: ResponseStatus = status
        private set

    public var answers: ImmutableList<QuestionAnswer> = answers
        private set

    public fun submit(
        form: Questionnaire,
        responses: ImmutableList<QuestionAnswer>,
    ) {
        check(status == ResponseStatus.IN_PROGRESS)
        require(questionnaire == form.publication.canonical)
        val items = form.items.associateBy { it.linkId }
        val groups = responses.groupBy { it.linkId }
        require(groups.keys.all { it in items })
        for (item in items.values) {
            val values = groups[item.linkId].orEmpty()
            require(!item.required || values.isNotEmpty())
            require(item.repeats || values.size <= 1)
            require(values.all { it.value.matches(item) })
        }
        answers = responses
        status = ResponseStatus.COMPLETED
    }
}
