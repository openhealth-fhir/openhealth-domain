package us.myong.openhealth.domain.model

public data class StayEnded(
    override val aggregateId: InpatientStayId,
    public val discharge: PatientDischarged,
) : DomainEvent<InpatientStay>
