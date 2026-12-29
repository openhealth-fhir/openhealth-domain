package us.myong.openhealth.domain.model

public data class OrganizationMoved(
    override val aggregateId: OrganizationId,
    public val previousParent: OrganizationId?,
    public val newParent: OrganizationId?,
    public val context: ActionContext,
) : DomainEvent<Organization>
