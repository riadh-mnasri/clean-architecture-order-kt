package io.github.riadhmnasri.cleanarchitectureorder.entities

/**
 * The most general business rule of this small system: an order needs at least
 * one line to exist. This class never imports anything from usecases,
 * interfaceadapters or frameworksdrivers.
 */
class Order private constructor(
    val id: OrderId,
    private val items: List<OrderLine>,
    val status: OrderStatus,
) {
    companion object {
        fun create(id: OrderId, items: List<OrderLine>): Order {
            if (items.isEmpty()) throw EmptyOrderError()
            return Order(id, items, OrderStatus.PENDING)
        }
    }

    fun totalAmount(): Money =
        items.fold(Money.zero(items.first().unitPrice.currency)) { sum, line -> sum.add(line.subtotal()) }

    fun lines(): List<OrderLine> = items
}
