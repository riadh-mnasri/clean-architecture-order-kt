package io.github.riadhmnasri.cleanarchitectureorder.frameworksdrivers

import io.github.riadhmnasri.cleanarchitectureorder.entities.Order
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderId
import io.github.riadhmnasri.cleanarchitectureorder.usecases.OrderGateway

/**
 * A real project would have PostgresOrderGateway here instead. This is the
 * outermost circle: framework and driver details, kept as thin as possible.
 */
class InMemoryOrderGateway : OrderGateway {
    private val storage = mutableMapOf<String, Order>()

    override fun save(order: Order) {
        storage[order.id.value] = order
    }

    override fun findById(id: OrderId): Order? = storage[id.value]
}
