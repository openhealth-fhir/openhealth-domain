package us.myong.openhealth.domain.model

import java.time.Instant

public data class SymptomLog(
    public val recordedAt: Instant,
    public val severity: Int? = null,
    public val description: String? = null,
    public val symptoms: ImmutableList<CodeableConcept> = immutableListOf(),
    public val notes: String? = null,
    public val entries: ImmutableList<SymptomEntry> = immutableListOf(),
    public val checkInId: DailyCheckInId? = null,
) {
    public val severityLevel: SymptomSeverity? get() = severity?.let(SymptomSeverity::from)

    init {
        require(severity == null || severity in 1..10)
        require(description == null || description.isNotBlank())
        require(notes == null || notes.isNotBlank())
        require(entries.isEmpty() || entries.map { it.symptom } == symptoms)
        require(checkInId == null || entries.isNotEmpty())
        require(severity != null || description != null || symptoms.isNotEmpty() || notes != null)
    }
}
