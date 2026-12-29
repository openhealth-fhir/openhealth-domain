package us.myong.openhealth.domain.model

public enum class OrganizationType(
    wire: String,
) : DirectoryCode {
    HEALTHCARE_PROVIDER("prov"),
    DEPARTMENT("dept"),
    TEAM("team"),
    GOVERNMENT("govt"),
    INSURANCE("ins"),
    PAYER("pay"),
    EDUCATION("edu"),
    RELIGIOUS("reli"),
    RESEARCH_SPONSOR("crs"),
    COMMUNITY_GROUP("cg"),
    BUSINESS("bus"),
    OTHER("other"),
    ;

    override val system: Namespace = Namespace("http://terminology.hl7.org/CodeSystem/organization-type")
    override val code: Code = Code(wire)
}
