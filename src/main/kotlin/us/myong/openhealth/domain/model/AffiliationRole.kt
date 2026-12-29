package us.myong.openhealth.domain.model

public enum class AffiliationRole(
    wire: String,
) : DirectoryCode {
    PROVIDER("provider"),
    AGENCY("agency"),
    RESEARCH("research"),
    PAYER("payer"),
    DIAGNOSTICS("diagnostics"),
    SUPPLIER("supplier"),
    INFORMATION_EXCHANGE("HIE/HIO"),
    MEMBER("member"),
    ;

    override val system: Namespace = Namespace("http://hl7.org/fhir/organization-role")
    override val code: Code = Code(wire)
}
