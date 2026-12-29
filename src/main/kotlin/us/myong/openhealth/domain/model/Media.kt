package us.myong.openhealth.domain.model

import java.time.Duration

public typealias MediaId = Id<Media>

public class Media(
    id: MediaId = MediaId(),
    public val status: EventStatus,
    public val content: Attachment,
    public val patientId: PatientId? = null,
    public val encounterId: EncounterId? = null,
    public val created: ClinicalTiming? = null,
    public val operator: CareProvider? = null,
    public val deviceId: DeviceId? = null,
    public val bodySite: CodeableConcept? = null,
    public val width: Int? = null,
    public val height: Int? = null,
    public val duration: Duration? = null,
    public val type: CodeableConcept? = null,
    public val modality: CodeableConcept? = null,
    public val view: CodeableConcept? = null,
    public val frames: Int? = null,
    public val sourceFrame: ImagingFrame? = null,
    public val original: MediaId? = null,
) : AggregateRoot<Media>(id) {
    init {
        require(width == null || width > 0)
        require(height == null || height > 0)
        require(duration == null || !duration.isNegative)
        require(frames == null || frames > 0)
        require(original != id)
    }
}
