package io.github.riadhmnasri.cleanarchitectureorder.usecases

import io.github.riadhmnasri.cleanarchitectureorder.entities.Order
import io.github.riadhmnasri.cleanarchitectureorder.entities.OrderId

/**
 * Output boundary: what this use case needs from the outside world. It is owned
 * by the use case layer; Frameworks & Drivers implements it, not the reverse.
 */
interface OrderGateway {
    fun save(order: Order)

    fun findById(id: OrderId): Order?
}
