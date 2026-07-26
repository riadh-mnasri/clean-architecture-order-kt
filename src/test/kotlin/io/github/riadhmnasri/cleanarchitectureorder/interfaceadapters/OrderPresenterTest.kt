package io.github.riadhmnasri.cleanarchitectureorder.interfaceadapters

import io.github.riadhmnasri.cleanarchitectureorder.entities.Money
import io.github.riadhmnasri.cleanarchitectureorder.entities.Order
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderId
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderLine
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class OrderPresenterTest {

    @Test
    fun `formats the total amount for display`() {
        // Given
        val order =
            Order.create(
                OrderId.generate(),
                listOf(OrderLine("Keyboard", quantity = 1, unitPrice = Money.of(8900, "EUR"))),
            )
        val presenter = OrderPresenter()

        // When
        val view = presenter.present(order)

        // Then
        assertThat(view.totalAmountDisplay).isEqualTo("89.00 EUR")
    }
}
