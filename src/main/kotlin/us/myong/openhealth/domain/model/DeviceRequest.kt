package us.myong.openhealth.domain.model

public typealias DeviceRequestId = Id<DeviceRequest>

public class DeviceRequest(
    id: DeviceRequestId = DeviceRequestId(),
    public val patientId: PatientId,
    public val intent: RequestIntent,
    public val device: DeviceChoice,
    public val status: RequestStatus? = null,
    public val priority: RequestPriority? = null,
    public val authored: ClinicalTime? = null,
    public val occurrence: ClinicalTiming? = null,
    public val requester: CareProvider? = null,
    public val reason: ConditionId? = null,
) : AggregateRoot<DeviceRequest>(id)
