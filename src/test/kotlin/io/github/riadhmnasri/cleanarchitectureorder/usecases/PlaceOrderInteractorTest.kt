package io.github.riadhmnasri.cleanarchitectureorder.usecases

import io.github.riadhmnasri.cleanarchitectureorder.entities.Money
import io.github.riadhmnasri.cleanarchitectureorder.entities.Order
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderId
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderLine
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

private class FakeOrderGateway : OrderGateway {
    private val storage = mutableMapOf<String, Order>()

    override fun save(order: Order) {
        storage[order.id.value] = order
    }

    override fun findById(id: OrderId): Order? = storage[id.value]
}

/**
 * The interactor is tested in complete isolation from any real database or
 * framework: a fake gateway is enough, since it honors the same output boundary.
 */
class PlaceOrderInteractorTest {

    @Test
    fun `saves the order and returns its id`() {
        // Given
        val gateway = FakeOrderGateway()
        val interactor = PlaceOrderInteractor(gateway)
        val command = PlaceOrderCommand(listOf(OrderLine("Keyboard", quantity = 1, unitPrice = Money.of(8900, "EUR"))))

        // When
        val orderId = interactor.execute(command)

        // Then
        assertThat(gateway.findById(orderId)).isNotNull
    }
}
