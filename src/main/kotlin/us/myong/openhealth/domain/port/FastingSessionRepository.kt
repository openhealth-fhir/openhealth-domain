package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.FastingSession
import us.myong.openhealth.domain.model.PersonalSubject

/** Enforce one open fasting interval per subject across concurrent inserts. */
public interface FastingSessionRepository : AggregateRepository<FastingSession> {
    public fun openFor(subject: PersonalSubject): Versioned<FastingSession>?
}
