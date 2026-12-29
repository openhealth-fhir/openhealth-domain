package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.ImportBatch
import us.myong.openhealth.domain.model.PersonalCollection

/** Adapters look up access material separately. The batch must belong to this exact request. */
public fun interface PersonalCollector {
    public fun collect(request: PersonalCollection): ImportBatch
}
