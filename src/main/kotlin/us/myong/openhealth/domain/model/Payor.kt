package us.myong.openhealth.domain.model

public sealed interface Payor {
    public data class Insurer(
        public val organizationId: OrganizationId,
    ) : Payor

    public data class Individual(
        public val patientId: PatientId,
    ) : Payor
}
