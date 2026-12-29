package us.myong.openhealth.domain.model

public data class Batch(
    public val lotNumber: String? = null,
    public val expiration: ClinicalDate? = null,
) {
    init {
        require(lotNumber == null || lotNumber.isNotBlank())
        require(lotNumber != null || expiration != null)
    }
}
