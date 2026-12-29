package us.myong.openhealth.domain.model

import kotlin.reflect.KClass

/** Patient scope is part of the identity of clinical resources, including imaging. */
public data class SourceRecordKey(
    public val provider: Namespace,
    public val type: KClass<*>,
    public val externalId: String,
    public val patientId: PatientId? = null,
    public val channel: MeasurementChannel? = null,
) {
    init {
        require(externalId.isNotBlank())
        require(channel == null || (requiresPatient && patientId != null))
    }

    public val requiresPatient: Boolean
        get() = type !in directoryTypes
}

private val directoryTypes =
    setOf(
        Patient::class,
        Organization::class,
        Practitioner::class,
        PractitionerRole::class,
        Medication::class,
        Location::class,
        HealthcareService::class,
        CodeSystem::class,
        ValueSet::class,
        ConceptMap::class,
    )
