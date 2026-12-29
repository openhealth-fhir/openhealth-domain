package us.myong.openhealth.domain.model

public data class MappingGroup(
    public val name: Code,
    public val source: Canonical,
    public val target: Canonical,
    public val rules: ImmutableList<Code>,
) {
    init {
        require(rules.isNotEmpty())
    }
}
