package us.myong.openhealth.domain.model

public data class FamilyMember(
    public val memberId: MemberId,
    public val relationship: CodeableConcept? = null,
)
