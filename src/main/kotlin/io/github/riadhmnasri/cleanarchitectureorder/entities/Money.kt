package io.github.riadhmnasri.cleanarchitectureorder.entities

/**
 * The innermost circle should be the last thing affected by any outer-circle change,
 * so it holds no annotation, no serialization concern, nothing but the rule itself.
 */
@ConsistentCopyVisibility
data class Money private constructor(val amountInCents: Int, val currency: String) {

    companion object {
        fun of(amountInCents: Int, currency: String): Money {
            if (amountInCents < 0) throw NegativeAmountError()
            return Money(amountInCents, currency)
        }

        fun zero(currency: String = "EUR"): Money = Money(0, currency)
    }

    fun add(other: Money): Money {
        assertSameCurrency(other)
        return of(amountInCents + other.amountInCents, currency)
    }

    fun multiply(factor: Int): Money = of(amountInCents * factor, currency)

    private fun assertSameCurrency(other: Money) {
        if (currency != other.currency) throw CurrencyMismatchError()
    }
}
