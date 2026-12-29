package us.myong.openhealth.domain.model

public data class ConceptMapping(
    public val source: Coding,
    public val target: Coding?,
    public val equivalence: Equivalence,
    public val comment: String? = null,
) {
    init {
        require((target == null) == (equivalence == Equivalence.UNMATCHED))
        require(source.system != null && (target == null || target.system != null))
    }
}
