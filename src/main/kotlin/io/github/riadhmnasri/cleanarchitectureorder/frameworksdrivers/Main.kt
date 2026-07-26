package io.github.riadhmnasri.cleanarchitectureorder.frameworksdrivers

import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderId
import io.github.riadhmnasri.cleanarchitectureorder.interfaceadapters.OrderLineRequest
import io.github.riadhmnasri.cleanarchitectureorder.interfaceadapters.OrderPresenter
import io.github.riadhmnasri.cleanarchitectureorder.interfaceadapters.PlaceOrderController
import io.github.riadhmnasri.cleanarchitectureorder.interfaceadapters.PlaceOrderRequest
import io.github.riadhmnasri.cleanarchitectureorder.usecases.PlaceOrderInteractor

/**
 * The composition root: the only place in the whole codebase that is allowed
 * to know about every layer at once, so it can wire them together.
 */
fun main() {
    val gateway = InMemoryOrderGateway()
    val interactor = PlaceOrderInteractor(gateway)
    val controller = PlaceOrderController(interactor)
    val presenter = OrderPresenter()

    val request =
        PlaceOrderRequest(
            items =
                listOf(
                    OrderLineRequest("Kotlin in Action", quantity = 1, unitPriceInCents = 3990, currency = "EUR"),
                    OrderLineRequest("Mechanical keyboard", quantity = 1, unitPriceInCents = 8900, currency = "EUR"),
                ),
        )

    val orderId = controller.handle(request)
    val order = gateway.findById(OrderId(orderId))
    val view = order?.let { presenter.present(it) }

    println("Order placed: ${view?.orderId}")
    println("Total: ${view?.totalAmountDisplay}")
}
