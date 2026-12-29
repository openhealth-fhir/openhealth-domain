package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.HydrationPlan
import us.myong.openhealth.domain.model.PersonalSubject

public interface HydrationPlanRepository : AggregateRepository<HydrationPlan> {
    public fun forSubject(subject: PersonalSubject): Versioned<HydrationPlan>?
}
