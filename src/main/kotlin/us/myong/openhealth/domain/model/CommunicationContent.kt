package us.myong.openhealth.domain.model

public sealed interface CommunicationContent {
    public data class Text(
        public val value: String,
    ) : CommunicationContent {
        init {
            require(value.isNotBlank())
        }
    }

    public data class Document(
        public val attachment: Attachment,
    ) : CommunicationContent

    public data class Reference(
        public val record: RecordLink<*>,
    ) : CommunicationContent
}
