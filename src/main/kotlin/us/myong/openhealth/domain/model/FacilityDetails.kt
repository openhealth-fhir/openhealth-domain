package us.myong.openhealth.domain.model

import java.time.Instant

public data class FacilityDetails(
    public val type: FacilityType,
    public val ykiho: Identifier? = null,
    public val classification: Coding? = null,
    public val province: Coding? = null,
    public val district: Coding? = null,
    public val established: ClinicalDate? = null,
    public val website: Namespace? = null,
    public val physicians: PhysicianCounts? = null,
    public val sourceUpdatedAt: Instant? = null,
)
