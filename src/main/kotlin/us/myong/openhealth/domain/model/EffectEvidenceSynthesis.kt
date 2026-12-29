package us.myong.openhealth.domain.model

public typealias EffectEvidenceSynthesisId = Id<EffectEvidenceSynthesis>

public class EffectEvidenceSynthesis(
    id: EffectEvidenceSynthesisId = EffectEvidenceSynthesisId(),
    public val publication: Publication,
    public val population: EvidenceVariableId,
    public val exposure: EvidenceVariableId,
    public val alternative: EvidenceVariableId,
    public val outcome: EvidenceVariableId,
    public val effects: ImmutableList<EvidenceEstimate> = immutableListOf(),
) : AggregateRoot<EffectEvidenceSynthesis>(id) {
    init {
        require(exposure != alternative)
    }
}
