package io.github.riadhmnasri.cleanarchitectureorder.interfaceadapters

import io.github.riadhmnasri.cleanarchitectureorder.entities.Order
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderId
import io.github.riadhmnasri.cleanarchitectureorder.usecases.PlaceOrder
import io.github.riadhmnasri.cleanarchitectureorder.usecases.PlaceOrderCommand
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

private class RecordingPlaceOrder : PlaceOrder {
    var receivedCommand: PlaceOrderCommand? = null

    override fun execute(command: PlaceOrderCommand): OrderId {
        receivedCommand = command
        return Order.create(OrderId.generate(), command.items).id
    }
}

class PlaceOrderControllerTest {

    @Test
    fun `translates a raw request into a place order command`() {
        // Given
        val placeOrder = RecordingPlaceOrder()
        val controller = PlaceOrderController(placeOrder)
        val request =
            PlaceOrderRequest(
                items = listOf(OrderLineRequest("Keyboard", quantity = 1, unitPriceInCents = 8900, currency = "EUR")),
            )

        // When
        controller.handle(request)

        // Then
        assertThat(placeOrder.receivedCommand?.items).hasSize(1)
        assertThat(placeOrder.receivedCommand?.items?.first()?.productName).isEqualTo("Keyboard")
    }

    @Test
    fun `returns the id of the newly placed order`() {
        // Given
        val placeOrder = RecordingPlaceOrder()
        val controller = PlaceOrderController(placeOrder)
        val request =
            PlaceOrderRequest(
                items = listOf(OrderLineRequest("Keyboard", quantity = 1, unitPriceInCents = 8900, currency = "EUR")),
            )

        // When
        val orderId = controller.handle(request)

        // Then
        assertThat(orderId).isNotBlank()
    }
}
