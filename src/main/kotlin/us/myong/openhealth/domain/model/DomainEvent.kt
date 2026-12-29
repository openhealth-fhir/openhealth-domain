package us.myong.openhealth.domain.model

public interface DomainEvent<A : AggregateRoot<A>> {
    public val aggregateId: Id<A>
}
