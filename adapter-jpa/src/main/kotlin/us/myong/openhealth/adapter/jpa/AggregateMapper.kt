package us.myong.openhealth.adapter.jpa

import us.myong.openhealth.domain.model.AggregateRoot
import us.myong.openhealth.domain.model.DomainEvent

/** Mapping belongs to the adapter. Updates must preserve the managed instance, primary key and version. */
public interface AggregateMapper<A : AggregateRoot<A>, E : AggregateEntity> {
    public fun create(aggregate: A): E

    public fun update(
        aggregate: A,
        entity: E,
    )

    /** Only events that have not yet been staged in the surrounding transaction are supplied. */
    public fun update(
        aggregate: A,
        entity: E,
        changes: List<DomainEvent<A>>,
    ): Unit = update(aggregate, entity)

    public fun restore(entity: E): A
}
