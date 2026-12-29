package us.myong.openhealth.domain.model

public sealed interface Dose {
    public data class Exact(
        public val amount: Quantity,
    ) : Dose {
        init {
            amount.requirePositiveAmount()
        }
    }

    public data class Range(
        public val amounts: QuantityRange,
    ) : Dose {
        init {
            amounts.low?.requirePositiveAmount()
            amounts.high?.requirePositiveAmount()
        }
    }
}
