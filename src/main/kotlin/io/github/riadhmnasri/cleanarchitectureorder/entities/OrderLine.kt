package io.github.riadhmnasri.cleanarchitectureorder.entities

data class OrderLine(val productName: String, val quantity: Int, val unitPrice: Money) {
    fun subtotal(): Money = unitPrice.multiply(quantity)
}
