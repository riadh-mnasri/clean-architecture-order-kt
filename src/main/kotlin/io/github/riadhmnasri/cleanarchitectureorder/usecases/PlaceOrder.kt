package io.github.riadhmnasri.cleanarchitectureorder.usecases

import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderId
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderLine

data class PlaceOrderCommand(val items: List<OrderLine>)

/**
 * Input boundary: the only way the outside world can trigger this use case.
 * An interface adapter (a controller) depends on this, never on the interactor directly.
 */
interface PlaceOrder {
    fun execute(command: PlaceOrderCommand): OrderId
}
