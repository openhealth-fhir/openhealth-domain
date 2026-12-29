package us.myong.openhealth.domain.model

public enum class PractitionerRoleCode(
    wire: String,
) : DirectoryCode {
    DOCTOR("doctor"),
    NURSE("nurse"),
    PHARMACIST("pharmacist"),
    RESEARCHER("researcher"),
    TEACHER("teacher"),
    ICT("ict"),
    ;

    override val system: Namespace = Namespace("http://terminology.hl7.org/CodeSystem/practitioner-role")
    override val code: Code = Code(wire)
}
