package us.myong.openhealth.domain.model

public data class BedOccupancy(
    public val stayId: InpatientStayId,
    public val encounterId: EncounterId,
    public val patientId: PatientId,
)
