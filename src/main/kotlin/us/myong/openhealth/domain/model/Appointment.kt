package us.myong.openhealth.domain.model

public typealias AppointmentId = Id<Appointment>

internal fun RecordLink<*>.requireAppointmentActor() {
    require(
        type in
            setOf(
                Patient::class,
                Practitioner::class,
                PractitionerRole::class,
                RelatedPerson::class,
                Device::class,
                HealthcareService::class,
                Location::class,
            ),
    )
}

public class Appointment(
    id: AppointmentId = AppointmentId(),
    status: AppointmentStatus,
    public val participants: ImmutableList<AppointmentParticipant>,
    window: TimeWindow? = null,
    slotId: SlotId? = null,
    public val service: HealthcareServiceId? = null,
    public val reasons: ImmutableList<CodeableConcept> = immutableListOf(),
    public val requested: ImmutableList<ClinicalPeriod> = immutableListOf(),
    public val basedOn: ImmutableList<ServiceRequestId> = immutableListOf(),
    public val description: String? = null,
    cancellationReason: CodeableConcept? = null,
) : AggregateRoot<Appointment>(id) {
    init {
        require(participants.isNotEmpty())
        require(description == null || description.isNotBlank())
        require(participants.distinctBy { it.actor }.size == participants.size)
        require(
            window != null ||
                status in setOf(AppointmentStatus.PROPOSED, AppointmentStatus.CANCELLED, AppointmentStatus.WAITLIST),
        )
        require(
            cancellationReason == null || status == AppointmentStatus.CANCELLED || status == AppointmentStatus.NOSHOW,
        )
    }

    public var status: AppointmentStatus = status
        private set

    public var window: TimeWindow? = window
        private set

    public var slotId: SlotId? = slotId
        private set

    public var cancellationReason: CodeableConcept? = cancellationReason
        private set

    public fun book(slot: Slot) {
        check(status in setOf(AppointmentStatus.PROPOSED, AppointmentStatus.PENDING, AppointmentStatus.WAITLIST))
        check(participants.none { it.required == true && it.status == ParticipationStatus.DECLINED })
        require(slotId == null || slotId == slot.id)
        require(window == null || window == slot.window)
        slot.reserve(id)
        slotId = slot.id
        window = slot.window
        status = AppointmentStatus.BOOKED
    }

    public fun cancel(
        slot: Slot,
        reason: CodeableConcept,
    ) {
        check(status == AppointmentStatus.BOOKED)
        require(slot.id == slotId && slot.window == window)
        slot.release(id)
        cancellationReason = reason
        status = AppointmentStatus.CANCELLED
    }

    public fun checkIn() {
        check(status == AppointmentStatus.BOOKED || status == AppointmentStatus.ARRIVED)
        status = AppointmentStatus.CHECKED_IN
    }

    public fun fulfill() {
        check(status == AppointmentStatus.CHECKED_IN)
        status = AppointmentStatus.FULFILLED
    }
}
