package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

public typealias InpatientStayId = Id<InpatientStay>

public class InpatientStay internal constructor(
    id: InpatientStayId = InpatientStayId(),
    public val encounterId: EncounterId,
    public val patientId: PatientId,
    firstBed: LocationId,
    admitted: OffsetDateTime,
) : AggregateRoot<InpatientStay>(id) {
    public var assignments: ImmutableList<BedAssignment> = immutableListOf(BedAssignment(firstBed, admitted))
        private set

    public var discharge: PatientDischarged? = null
        private set

    internal fun transfer(
        to: LocationId,
        at: OffsetDateTime,
    ) {
        check(discharge == null)
        require(to != assignments.last().bed)
        val closed = assignments.last().copy(until = at)
        assignments = ImmutableList(assignments.dropLast(1) + closed + BedAssignment(to, at))
    }

    internal fun discharge(
        at: OffsetDateTime,
        disposition: CodeableConcept,
    ): PatientDischarged {
        check(discharge == null)
        val closed = assignments.last().copy(until = at)
        val event = PatientDischarged(patientId, encounterId, at, disposition)
        assignments = ImmutableList(assignments.dropLast(1) + closed)
        discharge = event
        record(StayEnded(id, event))
        return event
    }
}
