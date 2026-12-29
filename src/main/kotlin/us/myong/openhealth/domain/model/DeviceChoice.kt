package us.myong.openhealth.domain.model

public sealed interface DeviceChoice {
    public data class Kind(
        public val code: CodeableConcept,
    ) : DeviceChoice

    public data class Individual(
        public val id: DeviceId,
    ) : DeviceChoice
}
