package us.myong.openhealth.domain.model

public typealias MemberConditionId = Id<MemberCondition>

/** Member tracking and clinical verification have separate lifecycles in legacy OpenHealth. */
public class MemberCondition(
    id: MemberConditionId = MemberConditionId(),
    public val patientId: PatientId,
    public val memberId: MemberId,
    public val conditionId: ConditionId? = null,
    public val primaryDiagnosis: Coding? = null,
    public val secondaryDiagnoses: ImmutableList<Coding> = immutableListOf(),
    public val status: TrackingStatus = TrackingStatus.SUSPECTED,
    public val severity: TrackingSeverity = TrackingSeverity.MINOR,
    public val milestones: DiseaseMilestones = DiseaseMilestones(),
    public val diagnosisFacility: TreatingFacility? = null,
    public val treatmentFacility: TreatingFacility? = null,
    public val treatmentPeriod: ClinicalPeriod? = null,
    public val treatmentPlan: String? = null,
    public val parent: MemberConditionId? = null,
    public val recurrenceCount: Int = 0,
    public val links: ImmutableList<ConditionLink> = immutableListOf(),
    followUp: FollowUp? = null,
) : AggregateRoot<MemberCondition>(id) {
    public val diagnosis: KcdDiagnosis? get() = primaryDiagnosis?.knownTerm as? KcdDiagnosis

    init {
        require(parent != id && recurrenceCount >= 0)
        require(links.distinctBy { it.type to it.target }.size == links.size)
    }

    public var followUp: FollowUp? = followUp
        private set

    public var relationships: ImmutableList<ConditionRelationship> = immutableListOf()
        private set

    public var symptomLogs: ImmutableList<SymptomLog> = immutableListOf()
        private set

    public fun scheduleFollowUp(visit: FollowUp) {
        followUp = visit
    }

    public fun recordSymptoms(entry: SymptomLog) {
        require(entry.checkInId == null) { "Use the member-checked path for a check-in" }
        symptomLogs = ImmutableList(symptomLogs + entry)
    }

    /** Take a snapshot only after the owner explicitly associates the check-in with this condition. */
    public fun recordSymptoms(
        profile: PersonalProfile,
        checkIn: DailyCheckIn,
        at: java.time.OffsetDateTime,
    ) {
        profile.requireOwner(PersonalSubject(memberId, patientId))
        require(checkIn.memberId == memberId && checkIn.date == at.toLocalDate())
        require(symptomLogs.none { it.checkInId == checkIn.id })
        val entries = checkIn.entry.symptoms
        val log =
            SymptomLog(
                at.toInstant(),
                symptoms = ImmutableList(entries.map { it.symptom }),
                entries = entries,
                checkInId = checkIn.id,
            )
        symptomLogs = ImmutableList(symptomLogs + log)
    }

    public fun relate(
        other: MemberCondition,
        type: RelationshipType,
        note: String? = null,
    ) {
        require(id != other.id && other.patientId == patientId && other.memberId == memberId)
        require(relationships.none { it.related == other.id })
        relationships = ImmutableList(relationships + ConditionRelationship(other.id, type, note))
    }
}
