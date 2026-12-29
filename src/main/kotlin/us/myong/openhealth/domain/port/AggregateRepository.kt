package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.AggregateRoot
import us.myong.openhealth.domain.model.Id

public interface AggregateRepository<A : AggregateRoot<A>> {
    public fun find(id: Id<A>): Versioned<A>?

    public fun insert(aggregate: A): Versioned<A>

    public fun update(snapshot: Versioned<A>): Versioned<A>
}
