package us.myong.openhealth.domain.model

public data class OperationIssue(
    public val severity: OperationSeverity,
    public val code: Code,
    public val details: CodeableConcept? = null,
    public val expressions: ImmutableList<String> = immutableListOf(),
) {
    public val issueType: IssueType = code.requireBinding(IssueType.entries)
}
