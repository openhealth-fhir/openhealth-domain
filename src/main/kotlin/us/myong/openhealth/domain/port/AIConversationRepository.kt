package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.AIConversation
import us.myong.openhealth.domain.model.Identifier

public interface AIConversationRepository : AggregateRepository<AIConversation> {
    public fun findBySession(session: Identifier): Versioned<AIConversation>?
}
