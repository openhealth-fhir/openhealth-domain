package us.myong.openhealth.domain.model

public typealias GoalId = Id<Goal>

public class Goal(
    id: GoalId = GoalId(),
    public val patientId: PatientId,
    public val description: CodeableConcept,
    status: GoalStatus,
    public val targets: ImmutableList<GoalTarget> = immutableListOf(),
    public val start: ClinicalDate? = null,
    public val addresses: ImmutableList<ConditionId> = immutableListOf(),
    public val priority: CodeableConcept? = null,
    public val expressedBy: InformationSource? = null,
    public val outcomes: ImmutableList<ObservationId> = immutableListOf(),
    achievement: CodeableConcept? = null,
) : AggregateRoot<Goal>(id) {
    init {
        require(start == null || targets.none { it.due != null && it.due.latest < start.earliest })
    }

    public var status: GoalStatus = status
        private set

    public var achievement: CodeableConcept? = achievement
        private set

    public fun complete(outcome: CodeableConcept) {
        check(status == GoalStatus.ACTIVE)
        achievement = outcome
        status = GoalStatus.COMPLETED
    }

    public fun recognize(
        profile: PersonalProfile,
        progress: GoalProgress,
        outcome: CodeableConcept,
    ): PersonalGoalAchieved? {
        profile.requireOwner(progress.subject)
        require(progress.subject.patientId == patientId && progress.goalId == id)
        require(targets.singleOrNull() == progress.target && progress.reached)
        if (status == GoalStatus.COMPLETED) return null
        complete(outcome)
        return record(PersonalGoalAchieved(id, progress))
    }
}
