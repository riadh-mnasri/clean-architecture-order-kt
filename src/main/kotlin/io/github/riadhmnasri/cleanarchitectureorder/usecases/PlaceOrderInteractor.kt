package io.github.riadhmnasri.cleanarchitectureorder.usecases

import io.github.riadhmnasri.cleanarchitectureorder.entities.Order
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderId

/**
 * Orchestrates a single use case: builds the entity, then saves it through the
 * output boundary. It never knows which concrete gateway is wired at runtime.
 */
class PlaceOrderInteractor(private val orders: OrderGateway) : PlaceOrder {

    override fun execute(command: PlaceOrderCommand): OrderId {
        val order = Order.create(OrderId.generate(), command.items)
        orders.save(order)
        return order.id
    }
}
