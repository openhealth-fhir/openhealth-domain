package us.myong.openhealth.domain.model

import java.time.OffsetDateTime

/** A short-lived comparison for one role. Values are kept out of the change event. */
public class PersonReview internal constructor(
    public val source: RecordVersion,
    public val target: RecordLink<*>,
    public val patientId: PatientId?,
    public val current: PersonDetails,
    public val proposed: PersonDetails,
    public val reviewedAt: OffsetDateTime,
    internal val profileActivation: Long?,
) {
    public val differences: ImmutableList<PersonField> = current.differences(proposed)
}
