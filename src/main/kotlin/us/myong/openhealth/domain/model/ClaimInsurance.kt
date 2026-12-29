package us.myong.openhealth.domain.model

public data class ClaimInsurance(
    public val sequence: Int,
    public val focal: Boolean,
    public val coverage: CoverageId,
    public val authorization: Identifier? = null,
) {
    init {
        require(sequence > 0)
    }
}
