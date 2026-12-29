package us.myong.openhealth.domain.model

import java.time.LocalDate

public data class ConditionLink(
    public val type: ConditionLinkType,
    public val target: Identifier,
    public val date: LocalDate? = null,
    public val note: String? = null,
)
