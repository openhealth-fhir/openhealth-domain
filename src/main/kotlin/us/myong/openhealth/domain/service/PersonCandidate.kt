package us.myong.openhealth.domain.service

import us.myong.openhealth.domain.model.ImmutableList
import us.myong.openhealth.domain.model.PersonField
import us.myong.openhealth.domain.model.PersonId

public data class PersonCandidate(
    public val personId: PersonId,
    public val conflicts: ImmutableList<PersonField>,
)
