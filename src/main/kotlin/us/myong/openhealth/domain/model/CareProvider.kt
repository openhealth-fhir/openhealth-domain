package us.myong.openhealth.domain.model

public sealed interface CareProvider {
    public data class Individual(
        public val practitionerId: PractitionerId,
    ) : CareProvider

    public data class Role(
        public val roleId: PractitionerRoleId,
    ) : CareProvider

    public data class Institution(
        public val organizationId: OrganizationId,
    ) : CareProvider
}
