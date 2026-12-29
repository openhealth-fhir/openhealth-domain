package us.myong.openhealth.domain.model

/** A reviewed change to the shared identity. A role keeps its own identifiers and clinical data. */
public data class PersonEdit(
    public val expectedVersion: Long,
    public val context: ActionContext,
    public val reason: Code,
) {
    init {
        require(expectedVersion > 0)
        context.requireHuman()
        require(context.occurredAt <= context.recordedAt)
    }
}
