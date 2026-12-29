package us.myong.openhealth.domain.model

public sealed interface InformationSource {
    public data object PatientSelf : InformationSource

    public data class Provider(
        public val provider: CareProvider,
    ) : InformationSource

    public data class RelatedPerson(
        public val relationship: CodeableConcept,
    ) : InformationSource
}
