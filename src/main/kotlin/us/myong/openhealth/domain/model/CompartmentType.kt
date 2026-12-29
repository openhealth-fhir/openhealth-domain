package us.myong.openhealth.domain.model

public enum class CompartmentType(
    wire: String,
) : BoundCode {
    PATIENT("Patient"),
    ENCOUNTER("Encounter"),
    RELATED_PERSON("RelatedPerson"),
    PRACTITIONER("Practitioner"),
    DEVICE("Device"),
    ;

    override val code: Code = Code(wire)
}
