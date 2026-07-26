package io.github.riadhmnasri.cleanarchitectureorder.entities

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class OrderTest {

    @Test
    fun `rejects an order with no line`() {
        // Given
        val id = OrderId.generate()

        // When / Then
        assertThatThrownBy { Order.create(id, emptyList()) }.isInstanceOf(EmptyOrderError::class.java)
    }

    @Test
    fun `computes the total amount across all lines`() {
        // Given
        val lines =
            listOf(
                OrderLine("Keyboard", quantity = 1, unitPrice = Money.of(8900, "EUR")),
                OrderLine("Mouse", quantity = 2, unitPrice = Money.of(2500, "EUR")),
            )

        // When
        val order = Order.create(OrderId.generate(), lines)

        // Then
        assertThat(order.totalAmount()).isEqualTo(Money.of(13900, "EUR"))
    }

    @Test
    fun `starts in the pending status`() {
        // Given
        val lines = listOf(OrderLine("Keyboard", quantity = 1, unitPrice = Money.of(8900, "EUR")))

        // When
        val order = Order.create(OrderId.generate(), lines)

        // Then
        assertThat(order.status).isEqualTo(OrderStatus.PENDING)
    }
}
