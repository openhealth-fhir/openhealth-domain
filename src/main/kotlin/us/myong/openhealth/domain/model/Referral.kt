package us.myong.openhealth.domain.model

import java.time.LocalDate

public typealias ReferralId = Id<Referral>

/** A referral starts pending; responses can only be recorded through lifecycle operations. */
public class Referral(
    id: ReferralId = ReferralId(),
    public val conditionId: MemberConditionId,
    public val patientId: PatientId,
    public val type: ReferralType,
    public val urgency: ReferralUrgency,
    public val referralDate: LocalDate,
    public val fromInstitution: ReferralInstitution? = null,
    public val toInstitution: ReferralInstitution? = null,
    public val reason: String? = null,
    public val fromDoctorName: String? = null,
    public val toDoctorName: String? = null,
    public val department: String? = null,
    public val serviceRequestId: ServiceRequestId? = null,
) : AggregateRoot<Referral>(id) {
    init {
        require(reason == null || reason.isNotBlank()) { "Referral reason must not be blank" }
        require(fromDoctorName == null || fromDoctorName.isNotBlank())
        require(toDoctorName == null || toDoctorName.isNotBlank())
        require(department == null || department.isNotBlank())
    }

    public var status: ReferralStatus = ReferralStatus.PENDING
        private set

    /** Date of the most recent response, including completion. */
    public var responseDate: LocalDate? = null
        private set

    public var responseNotes: String? = null
        private set

    public fun accept(
        date: LocalDate,
        notes: String? = null,
    ) {
        check(status == ReferralStatus.PENDING) { "Only pending referrals can be accepted" }
        respond(ReferralStatus.ACCEPTED, date, notes)
    }

    public fun decline(
        date: LocalDate,
        notes: String? = null,
    ) {
        check(status == ReferralStatus.PENDING) { "Only pending referrals can be declined" }
        respond(ReferralStatus.DECLINED, date, notes)
    }

    public fun complete(
        date: LocalDate,
        notes: String? = responseNotes,
    ) {
        check(status == ReferralStatus.ACCEPTED) { "Only accepted referrals can be completed" }
        respond(ReferralStatus.COMPLETED, date, notes)
    }

    private fun respond(
        next: ReferralStatus,
        date: LocalDate,
        notes: String?,
    ) {
        require(!date.isBefore(responseDate ?: referralDate)) { "Response date must not precede the previous event" }
        responseDate = date
        responseNotes = notes
        status = next
    }
}
