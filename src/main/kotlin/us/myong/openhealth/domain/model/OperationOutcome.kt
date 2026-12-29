package us.myong.openhealth.domain.model

public typealias OperationOutcomeId = Id<OperationOutcome>

public class OperationOutcome(
    id: OperationOutcomeId = OperationOutcomeId(),
    public val issues: ImmutableList<OperationIssue>,
) : AggregateRoot<OperationOutcome>(id) {
    init {
        require(issues.isNotEmpty())
    }

    public val hasErrors: Boolean
        get() = issues.any { it.severity == OperationSeverity.ERROR || it.severity == OperationSeverity.FATAL }
}
