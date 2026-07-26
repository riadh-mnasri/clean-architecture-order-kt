package io.github.riadhmnasri.cleanarchitectureorder.interfaceadapters

import io.github.riadhmnasri.cleanarchitectureorder.entities.Order
import java.util.Locale

data class OrderView(val orderId: String, val totalAmountDisplay: String)

/**
 * Turns an entity into whatever shape is convenient for display. The entity
 * itself never knows how it will be rendered.
 */
class OrderPresenter {
    fun present(order: Order): OrderView {
        val total = order.totalAmount()
        val display = String.format(Locale.ROOT, "%.2f %s", total.amountInCents / 100.0, total.currency)
        return OrderView(orderId = order.id.value, totalAmountDisplay = display)
    }
}
