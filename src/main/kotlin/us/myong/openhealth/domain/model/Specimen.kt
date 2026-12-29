package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

public typealias SpecimenId = Id<Specimen>

public class Specimen(
    id: SpecimenId = SpecimenId(),
    public val patientId: PatientId,
    public val type: CodeableConcept,
    public val status: SpecimenStatus? = null,
    public val accessionIdentifier: Identifier? = null,
    public val collection: SpecimenCollection? = null,
    public val receivedAt: OffsetDateTime? = null,
    public val parents: ImmutableList<SpecimenId> = immutableListOf(),
    public val requests: ImmutableList<ServiceRequestId> = immutableListOf(),
    public val conditions: ImmutableList<CodeableConcept> = immutableListOf(),
) : AggregateRoot<Specimen>(id) {
    init {
        require(id !in parents)
        val collected =
            when (val time = collection?.collected) {
                is ClinicalPeriod -> time.end ?: time.start
                is ClinicalTime -> time
                null -> null
            }
        require(receivedAt == null || collected == null || !ClinicalTime.At(receivedAt).precedes(collected))
    }
}
