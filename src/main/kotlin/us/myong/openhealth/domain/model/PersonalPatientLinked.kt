package us.myong.openhealth.domain.model

public data class PersonalPatientLinked(
    override val aggregateId: PersonalProfileId,
    public val subject: PersonalSubject,
    public val context: ActionContext,
) : DomainEvent<PersonalProfile>
