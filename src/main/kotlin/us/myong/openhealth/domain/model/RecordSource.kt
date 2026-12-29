package us.myong.openhealth.domain.model

public enum class RecordSource {
    MANUAL,
    FHIR_BUNDLE,
    PROVIDER_IMPORT,
    APPLE_HEALTH,
    DOCUMENT_PARSE,
    AI_GENERATED,
    PAYMENT_STATEMENT,
}
