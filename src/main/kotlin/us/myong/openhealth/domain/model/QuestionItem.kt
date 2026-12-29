package us.myong.openhealth.domain.model

public data class QuestionItem(
    public val linkId: Code,
    public val type: QuestionType,
    public val text: String,
    public val required: Boolean = false,
    public val repeats: Boolean = false,
    public val options: ImmutableList<Coding> = immutableListOf(),
) {
    init {
        require(text.isNotBlank())
        require(type == QuestionType.CHOICE || type == QuestionType.OPEN_CHOICE || options.isEmpty())
    }
}
