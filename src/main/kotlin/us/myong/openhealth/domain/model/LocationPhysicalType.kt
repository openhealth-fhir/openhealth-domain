package us.myong.openhealth.domain.model

public enum class LocationPhysicalType(
    wire: String,
) : DirectoryCode {
    SITE("si"),
    BUILDING("bu"),
    WING("wi"),
    WARD("wa"),
    LEVEL("lvl"),
    CORRIDOR("co"),
    ROOM("ro"),
    BED("bd"),
    VEHICLE("ve"),
    HOUSE("ho"),
    CABINET("ca"),
    ROAD("rd"),
    AREA("area"),
    JURISDICTION("jdn"),
    ;

    override val system: Namespace = Namespace("http://terminology.hl7.org/CodeSystem/location-physical-type")
    override val code: Code = Code(wire)
}
