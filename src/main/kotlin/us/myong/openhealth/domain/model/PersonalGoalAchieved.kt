package us.myong.openhealth.domain.model

public data class PersonalGoalAchieved(
    override val aggregateId: GoalId,
    public val progress: GoalProgress,
) : DomainEvent<Goal> {
    init {
        require(aggregateId == progress.goalId && progress.reached)
    }
}
