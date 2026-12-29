package us.myong.openhealth.domain.model

public enum class AppointmentStatus {
    PROPOSED,
    PENDING,
    BOOKED,
    ARRIVED,
    FULFILLED,
    CANCELLED,
    NOSHOW,
    ENTERED_IN_ERROR,
    CHECKED_IN,
    WAITLIST,
}
