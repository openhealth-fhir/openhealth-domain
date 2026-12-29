package us.myong.openhealth.domain.model

public data class FacilityDetailsChanged(
    override val aggregateId: OrganizationId,
    public val context: ActionContext,
) : DomainEvent<Organization>
