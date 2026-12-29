package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.MemberId
import us.myong.openhealth.domain.model.PersonalNote

public interface PersonalNoteRepository : AggregateRepository<PersonalNote> {
    public fun forMember(memberId: MemberId): List<Versioned<PersonalNote>>

    public fun forMember(
        memberId: MemberId,
        request: PageRequest,
    ): PageResult<Versioned<PersonalNote>> = forMember(memberId).page(request)
}
