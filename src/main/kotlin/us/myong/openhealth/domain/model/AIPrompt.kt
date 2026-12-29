package us.myong.openhealth.domain.model

public typealias AIPromptId = Id<AIPrompt>

public class AIPrompt(
    id: AIPromptId = AIPromptId(),
    public val name: String,
    public val settings: AIPromptSettings,
    public val template: String,
    public val revision: Long,
    public val category: Code? = null,
    public val systemPrompt: Boolean = false,
    active: Boolean = true,
) : AggregateRoot<AIPrompt>(id) {
    init {
        require(name.isNotBlank() && template.isNotBlank() && revision > 0)
    }

    public var active: Boolean = active
        private set

    public fun select(): AIPromptRevision {
        check(active)
        return AIPromptRevision(id, revision)
    }

    public fun retire() {
        check(active)
        active = false
    }
}
