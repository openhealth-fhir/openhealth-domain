package us.myong.openhealth.domain.model

public typealias EventDefinitionId = Id<EventDefinition>

public class EventDefinition(
    id: EventDefinitionId = EventDefinitionId(),
    public val publication: Publication,
    public val triggers: ImmutableList<ClinicalTrigger>,
    public val purpose: String? = null,
    public val usage: String? = null,
) : AggregateRoot<EventDefinition>(id) {
    init {
        require(triggers.isNotEmpty())
        require(purpose == null || purpose.isNotBlank())
        require(usage == null || usage.isNotBlank())
    }
}
