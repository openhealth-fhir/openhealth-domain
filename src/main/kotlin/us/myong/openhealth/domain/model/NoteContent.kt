package us.myong.openhealth.domain.model

public data class NoteContent(
    public val text: String,
    public val title: String? = null,
    public val category: Code? = null,
) {
    init {
        require(text.isNotBlank() && (title == null || title.isNotBlank()))
    }
}
