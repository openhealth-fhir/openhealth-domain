package us.myong.openhealth.domain.model

public sealed interface ImmunizationOccurrence {
    public data class Dated(
        public val time: ClinicalTime,
    ) : ImmunizationOccurrence

    public data class Reported(
        public val description: String,
    ) : ImmunizationOccurrence {
        init {
            require(description.isNotBlank())
        }
    }
}
