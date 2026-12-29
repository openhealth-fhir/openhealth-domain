package us.myong.openhealth.domain.model

public typealias FamilyMemberHistoryId = Id<FamilyMemberHistory>

public class FamilyMemberHistory(
    id: FamilyMemberHistoryId = FamilyMemberHistoryId(),
    public val patientId: PatientId,
    public val relationship: CodeableConcept,
    public val status: FamilyHistoryStatus,
    public val recordedAt: ClinicalTime? = null,
    public val birthDate: ClinicalDate? = null,
    public val vitalStatus: VitalStatus? = null,
    public val conditions: ImmutableList<RelativeCondition> = immutableListOf(),
    public val absentReason: CodeableConcept? = null,
) : AggregateRoot<FamilyMemberHistory>(id) {
    init {
        require(absentReason == null || conditions.isEmpty())
        val death = (vitalStatus as? VitalStatus.Deceased)?.whenDied
        require(birthDate == null || death == null || !death.precedes(ClinicalTime.On(birthDate)))
        require(vitalStatus != VitalStatus.Alive || conditions.none { it.contributedToDeath == true })
    }
}
