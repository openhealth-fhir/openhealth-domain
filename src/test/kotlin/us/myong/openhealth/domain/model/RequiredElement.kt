package us.myong.openhealth.domain.model

internal data class RequiredElement(
    val resource: String,
    val name: String,
    val maximum: String,
    val property: String,
    val binding: String,
)
