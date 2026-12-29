package us.myong.openhealth.domain.model

import java.math.BigDecimal
import java.util.Currency

public data class Money(
    public val amount: BigDecimal,
    public val currency: Currency,
) {
    public operator fun plus(other: Money): Money {
        require(currency == other.currency)
        return copy(amount = amount + other.amount)
    }
}
