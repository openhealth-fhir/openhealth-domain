package us.myong.openhealth.domain.model

public data class PersonalCollectionStarted(
    public val collection: PersonalCollection,
) : DomainEvent<PersonalConnection> {
    override val aggregateId: PersonalConnectionId get() = collection.connectionId
}
