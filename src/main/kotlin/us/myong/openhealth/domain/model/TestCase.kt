package us.myong.openhealth.domain.model

public data class TestCase(
    public val name: Code,
    public val operations: ImmutableList<Code>,
) {
    init {
        require(operations.isNotEmpty())
    }
}
