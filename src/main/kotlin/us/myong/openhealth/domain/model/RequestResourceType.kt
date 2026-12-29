package us.myong.openhealth.domain.model

public enum class RequestResourceType(
    wire: String,
) : BoundCode {
    APPOINTMENT("Appointment"),
    APPOINTMENT_RESPONSE("AppointmentResponse"),
    CARE_PLAN("CarePlan"),
    CLAIM("Claim"),
    COMMUNICATION_REQUEST("CommunicationRequest"),
    CONTRACT("Contract"),
    DEVICE_REQUEST("DeviceRequest"),
    ENROLLMENT_REQUEST("EnrollmentRequest"),
    IMMUNIZATION_RECOMMENDATION("ImmunizationRecommendation"),
    MEDICATION_REQUEST("MedicationRequest"),
    NUTRITION_ORDER("NutritionOrder"),
    SERVICE_REQUEST("ServiceRequest"),
    SUPPLY_REQUEST("SupplyRequest"),
    TASK("Task"),
    VISION_PRESCRIPTION("VisionPrescription"),
    ;

    override val code: Code = Code(wire)
}
