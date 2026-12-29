package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.PersonalMetric
import us.myong.openhealth.domain.model.PersonalSubject

public interface PersonalMetricRepository : AggregateRepository<PersonalMetric> {
    public fun forSubject(subject: PersonalSubject): List<Versioned<PersonalMetric>>

    public fun forSubject(
        subject: PersonalSubject,
        request: PageRequest,
    ): PageResult<Versioned<PersonalMetric>> = forSubject(subject).page(request)
}
