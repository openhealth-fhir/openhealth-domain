package us.myong.openhealth.domain.model

public data class PersonLink(
    public val target: RecordLink<*>,
    public val assurance: IdentityAssurance? = null,
) {
    init {
        target.requirePersonTarget()
    }
}
