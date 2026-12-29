package us.myong.openhealth.domain.model

@JvmInline
public value class Code(
    public val value: String,
) {
    init {
        require(value.isNotBlank() && value == value.trim() && "  " !in value)
        require(value.none { it.isWhitespace() && it != ' ' })
    }
}
