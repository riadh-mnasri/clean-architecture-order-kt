package io.github.riadhmnasri.cleanarchitectureorder.entities

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class MoneyTest {

    @Test
    fun `two amounts with the same value and currency are equal`() {
        // Given
        val first = Money.of(1000, "EUR")
        val second = Money.of(1000, "EUR")

        // When / Then
        assertThat(first).isEqualTo(second)
    }

    @Test
    fun `rejects a negative amount`() {
        // Given / When / Then
        assertThatThrownBy { Money.of(-1, "EUR") }.isInstanceOf(NegativeAmountError::class.java)
    }

    @Test
    fun `refuses to add amounts in different currencies`() {
        // Given
        val euros = Money.of(1000, "EUR")
        val dollars = Money.of(1000, "USD")

        // When / Then
        assertThatThrownBy { euros.add(dollars) }.isInstanceOf(CurrencyMismatchError::class.java)
    }
}
