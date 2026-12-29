package us.myong.openhealth.domain.model

public data class Coding(
    public val code: Code,
    public val system: Namespace? = null,
    public val version: String? = null,
    public val display: String? = null,
    public val userSelected: Boolean? = null,
) {
    public val medicalSystem: MedicalCodeSystem? get() = system?.let(MedicalCodeSystem::from)
    public val knownTerm: MedicalTerm? get() = MedicalTerm.from(this)

    init {
        require(version == null || version.isNotBlank())
        require(display == null || display.isNotBlank())
    }
}
