package us.myong.openhealth.domain.model

public data class ConditionRelationship(
    public val related: MemberConditionId,
    public val type: RelationshipType,
    public val note: String? = null,
)
