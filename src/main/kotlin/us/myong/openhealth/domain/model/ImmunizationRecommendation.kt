package us.myong.openhealth.domain.model

public typealias ImmunizationRecommendationId = Id<ImmunizationRecommendation>

public class ImmunizationRecommendation(
    id: ImmunizationRecommendationId = ImmunizationRecommendationId(),
    public val patientId: PatientId,
    public val date: ClinicalTime,
    public val recommendations: ImmutableList<ImmunizationForecast>,
    public val authority: OrganizationId? = null,
) : AggregateRoot<ImmunizationRecommendation>(id) {
    init {
        require(recommendations.isNotEmpty())
    }
}
