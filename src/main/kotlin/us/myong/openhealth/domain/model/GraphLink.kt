package us.myong.openhealth.domain.model

public data class GraphLink(
    public val path: Code,
    public val target: Code,
    public val profile: Canonical? = null,
) {
    public val targetType: R4ResourceType = requireNotNull(R4ResourceType.from(target))
}
