package us.myong.openhealth.domain.model

public data class ClinicalTrigger(
    public val type: Code,
    public val name: Code? = null,
    public val timing: Schedule? = null,
    public val dataType: Code? = null,
) {
    public val triggerType: TriggerType = type.requireBinding(TriggerType.entries)
    public val dataRequirement: R4Type? = dataType?.let { requireNotNull(R4Type.from(it)) }

    init {
        require(timing == null || dataType == null)
        when (triggerType) {
            TriggerType.NAMED_EVENT -> require(name != null)
            TriggerType.PERIODIC -> require(timing != null)
            else -> require(dataType != null)
        }
    }
}
