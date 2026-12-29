package us.myong.openhealth.domain.model

import java.time.Instant
import java.time.LocalDate

public typealias PatientId = Id<Patient>

public class Patient(
    id: PatientId = PatientId(),
    demographics: Demographics = Demographics(),
    identifiers: ImmutableList<Identifier> = immutableListOf(),
    emergencyContacts: ImmutableList<PatientContact> = immutableListOf(),
    generalPractitioners: ImmutableList<CareProvider> = immutableListOf(),
    managingOrganization: OrganizationId? = null,
    status: PatientStatus? = null,
) : AggregateRoot<Patient>(id),
    PersonRole {
    public var careTeam: PatientCareTeam =
        PatientCareTeam(emergencyContacts, generalPractitioners, managingOrganization)
        private set
    public val emergencyContacts: ImmutableList<PatientContact> get() = careTeam.emergencyContacts
    public val generalPractitioners: ImmutableList<CareProvider> get() = careTeam.generalPractitioners
    public val managingOrganization: OrganizationId? get() = careTeam.managingOrganization
    override val personDetails: PersonDetails get() = demographics.personDetails
    private var lastStatusAt: Instant? = null
    public var status: PatientStatus? = status
        private set

    public var demographics: Demographics = demographics
        private set

    public var identifiers: ImmutableList<Identifier> = identifiers
        private set

    public fun addIdentifier(identifier: Identifier) {
        check(status != PatientStatus.ENTERED_IN_ERROR)
        if (identifier in identifiers) return
        identifiers = ImmutableList(identifiers + identifier)
    }

    public fun updateDemographics(details: Demographics) {
        check(status != PatientStatus.ENTERED_IN_ERROR)
        demographics = details
    }

    public fun updateCareTeam(
        team: PatientCareTeam,
        context: ActionContext,
    ) {
        check(status == null || status == PatientStatus.ACTIVE)
        context.requireHuman()
        if (careTeam == team) return
        careTeam = team
        record(PatientCareTeamChanged(id, context))
    }

    public fun emergencyContactsOn(date: LocalDate): ImmutableList<PatientContact> =
        ImmutableList(emergencyContacts.filter { it.period?.includes(date) != false })

    internal fun applyDetails(
        details: PersonDetails,
        approval: PersonDetailsApplied<Patient>,
    ) {
        updateDemographics(demographics.withPersonDetails(details))
        record(approval)
    }

    public fun deactivate(at: Instant): PatientDeactivated {
        check(status == PatientStatus.ACTIVE || status == null)
        require(lastStatusAt?.isAfter(at) != true)
        status = PatientStatus.INACTIVE
        lastStatusAt = at
        return record(PatientDeactivated(id, at))
    }

    public fun reactivate(context: ActionContext): PatientReactivated {
        check(status == PatientStatus.INACTIVE)
        context.requireHuman()
        require(lastStatusAt?.isAfter(context.occurredAt) != true)
        status = PatientStatus.ACTIVE
        lastStatusAt = context.occurredAt
        return record(PatientReactivated(id, context))
    }
}
