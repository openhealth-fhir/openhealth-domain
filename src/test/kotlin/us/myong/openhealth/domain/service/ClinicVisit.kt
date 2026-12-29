package us.myong.openhealth.domain.service

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import us.myong.openhealth.domain.model.Appointment
import us.myong.openhealth.domain.model.AppointmentId
import us.myong.openhealth.domain.model.AppointmentParticipant
import us.myong.openhealth.domain.model.AppointmentSchedule
import us.myong.openhealth.domain.model.AppointmentScheduleId
import us.myong.openhealth.domain.model.AppointmentStatus
import us.myong.openhealth.domain.model.ClinicalPeriod
import us.myong.openhealth.domain.model.CodeableConcept
import us.myong.openhealth.domain.model.Coding
import us.myong.openhealth.domain.model.HealthcareService
import us.myong.openhealth.domain.model.HealthcareServiceId
import us.myong.openhealth.domain.model.Location
import us.myong.openhealth.domain.model.LocationId
import us.myong.openhealth.domain.model.LocationStatus
import us.myong.openhealth.domain.model.Organization
import us.myong.openhealth.domain.model.OrganizationId
import us.myong.openhealth.domain.model.OrganizationType
import us.myong.openhealth.domain.model.ParticipationStatus
import us.myong.openhealth.domain.model.Practitioner
import us.myong.openhealth.domain.model.PractitionerId
import us.myong.openhealth.domain.model.PractitionerRole
import us.myong.openhealth.domain.model.PractitionerRoleCode
import us.myong.openhealth.domain.model.PractitionerRoleId
import us.myong.openhealth.domain.model.Qualification
import us.myong.openhealth.domain.model.Slot
import us.myong.openhealth.domain.model.SlotId
import us.myong.openhealth.domain.model.SlotStatus
import us.myong.openhealth.domain.model.immutableListOf
import us.myong.openhealth.domain.model.reference
import java.time.ZoneId

internal class ClinicVisit {
    val hospital =
        Organization(
            OrganizationId("hospital"),
            "Hospital",
            types = immutableListOf(OrganizationType.HEALTHCARE_PROVIDER.concept()),
        )
    val unit =
        Organization(
            OrganizationId("department"),
            "Department",
            types = immutableListOf(OrganizationType.DEPARTMENT.concept()),
            parent = hospital.id,
        )
    var room = Location(LocationId("room"), "Office", LocationStatus.ACTIVE, managingOrganization = unit.id)
    var service =
        HealthcareService(
            HealthcareServiceId("clinic"),
            "Clinic",
            unit.id,
            locations = immutableListOf(room.id),
        )

    fun clinician(
        validity: ClinicalPeriod? = null,
        active: Boolean? = null,
    ) = Practitioner(
        PractitionerId("dr"),
        qualifications =
            immutableListOf(
                Qualification(CodeableConcept(immutableListOf(needed)), validDuring = validity),
            ),
        active = active,
    )

    var doctor = clinician()
    var role =
        PractitionerRole(
            PractitionerRoleId("staff"),
            doctor.id,
            unit.id,
            immutableListOf(PractitionerRoleCode.DOCTOR.concept()),
            locations = immutableListOf(room.id),
            services = immutableListOf(service.id),
        )
    var schedule =
        AppointmentSchedule(
            AppointmentScheduleId("schedule"),
            immutableListOf(role.reference(), service.reference(), room.reference()),
        )
    var slot = Slot(SlotId("slot"), schedule.id, visit, SlotStatus.FREE)
    var request =
        Appointment(
            AppointmentId("visit"),
            AppointmentStatus.PROPOSED,
            immutableListOf(AppointmentParticipant(role.reference(), ParticipationStatus.ACCEPTED)),
            service = service.id,
        )

    fun book(qualification: Coding? = needed) =
        OutpatientBooking.book(
            request,
            slot,
            schedule,
            doctor,
            role,
            hospital,
            service,
            room,
            ZoneId.of("Asia/Seoul"),
            unit,
            qualification,
        )

    fun rejected() {
        shouldThrow<IllegalArgumentException> { book() }
        request.status shouldBe AppointmentStatus.PROPOSED
        slot.status shouldBe SlotStatus.FREE
        slot.reservedFor shouldBe null
    }
}
