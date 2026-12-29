package us.myong.openhealth.domain.model

public data class SequenceVariant(
    public val start: Int,
    public val end: Int,
    public val observed: String,
    public val reference: String,
) {
    init {
        require(start >= 0 && end >= start)
        require(observed != reference)
    }
}
