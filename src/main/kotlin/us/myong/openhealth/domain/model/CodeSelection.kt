package us.myong.openhealth.domain.model

public data class CodeSelection(
    public val system: Namespace,
    public val version: String? = null,
    public val codes: ImmutableList<Code> = immutableListOf(),
) {
    init {
        require(version == null || version.isNotBlank())
        require(codes.distinct().size == codes.size)
    }

    internal fun matches(coding: Coding): Boolean =
        system == coding.system &&
            (version == null || version == coding.version) &&
            (codes.isEmpty() || coding.code in codes)
}
