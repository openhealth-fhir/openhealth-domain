package us.myong.openhealth.domain.model

public data class ServiceClosure(
    public val during: TimeWindow,
    public val description: String,
) {
    init {
        require(description.isNotBlank())
    }
}
