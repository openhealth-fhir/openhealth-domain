package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.AggregateRoot
import us.myong.openhealth.domain.model.DomainEvent
import us.myong.openhealth.domain.model.Id

/** Append in the same transaction as the aggregate. Delivery to external subscribers happens after commit. */
public fun interface EventOutbox<A : AggregateRoot<A>> {
    public fun append(
        id: Id<A>,
        version: Long,
        events: List<DomainEvent<A>>,
    )
}
