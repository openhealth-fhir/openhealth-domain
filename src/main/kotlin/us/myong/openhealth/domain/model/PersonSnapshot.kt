package us.myong.openhealth.domain.model

public data class PersonSnapshot(
    public val id: PersonId,
    public val details: PersonDetails,
    public val identifiers: ImmutableList<Identifier>,
    public val active: Boolean?,
    public val links: ImmutableList<PersonLink>,
    public val history: ImmutableList<PersonRevised>,
)
