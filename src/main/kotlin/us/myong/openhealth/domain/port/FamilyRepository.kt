package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.Family
import us.myong.openhealth.domain.model.MemberId

public interface FamilyRepository : AggregateRepository<Family> {
    public fun forMember(memberId: MemberId): Versioned<Family>?
}
