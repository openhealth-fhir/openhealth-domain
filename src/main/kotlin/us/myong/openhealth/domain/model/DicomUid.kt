package us.myong.openhealth.domain.model

@JvmInline
public value class DicomUid(
    public val value: String,
) {
    init {
        require(value.length in 1..64)
        require(
            value.split('.').all { part ->
                part.isNotEmpty() && part.all { it in '0'..'9' } && (part.length == 1 || part.first() != '0')
            },
        )
    }
}
