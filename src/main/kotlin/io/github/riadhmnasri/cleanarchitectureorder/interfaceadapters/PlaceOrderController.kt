package io.github.riadhmnasri.cleanarchitectureorder.interfaceadapters

import io.github.riadhmnasri.cleanarchitectureorder.entities.Money
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderLine
import io.github.riadhmnasri.cleanarchitectureorder.usecases.PlaceOrder
import io.github.riadhmnasri.cleanarchitectureorder.usecases.PlaceOrderCommand

data class OrderLineRequest(val productName: String, val quantity: Int, val unitPriceInCents: Int, val currency: String)

data class PlaceOrderRequest(val items: List<OrderLineRequest>)

/**
 * Translates a plain, framework-friendly request into the use case's own
 * vocabulary. A real HTTP controller would parse JSON into PlaceOrderRequest
 * first; this class would not change at all.
 */
class PlaceOrderController(private val placeOrder: PlaceOrder) {

    fun handle(request: PlaceOrderRequest): String {
        val command =
            PlaceOrderCommand(
                items =
                    request.items.map { line ->
                        OrderLine(line.productName, line.quantity, Money.of(line.unitPriceInCents, line.currency))
                    },
            )
        return placeOrder.execute(command).value
    }
}
