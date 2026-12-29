package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.AggregateRoot

/** The repository version belongs to a stored snapshot, independently of clinical record revisions. */
public data class Versioned<A : AggregateRoot<A>>(
    public val aggregate: A,
    public val version: Long,
) {
    init {
        require(version >= 0)
    }
}
