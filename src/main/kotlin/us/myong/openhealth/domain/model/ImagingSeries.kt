package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

public data class ImagingSeries(
    public val uid: DicomUid,
    public val modality: Coding,
    public val instances: ImmutableList<ImagingInstance> = immutableListOf(),
    public val number: Int? = null,
    public val bodySite: Coding? = null,
    public val laterality: Coding? = null,
    public val started: OffsetDateTime? = null,
    public val description: String? = null,
    public val endpoints: ImmutableList<EndpointId> = immutableListOf(),
    public val performers: ImmutableList<CareProvider> = immutableListOf(),
) {
    private val instancesByUid = instances.associateBy { it.uid }

    internal fun instance(uid: DicomUid): ImagingInstance? = instancesByUid[uid]

    public val acquisition: ImagingModality? get() = modality.knownTerm as? ImagingModality
    public val side: BodyLaterality? get() = laterality?.knownTerm as? BodyLaterality

    init {
        require(number == null || number >= 0)
        require(description == null || description.isNotBlank())
        require(endpoints.distinct().size == endpoints.size)
        require(instancesByUid.size == instances.size)
        require(instances.none { it.uid == uid })
    }
}
