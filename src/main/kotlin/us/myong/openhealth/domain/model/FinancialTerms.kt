package us.myong.openhealth.domain.model

public enum class FinancialStatus { ACTIVE, CANCELLED, DRAFT, ENTERED_IN_ERROR }

internal fun List<ClaimInsurance>.hasPrimaryCoverage(): Boolean =
    count { it.focal } == 1 && distinctBy { it.sequence }.size == size
