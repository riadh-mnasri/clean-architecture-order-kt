package io.github.riadhmnasri.cleanarchitectureorder.entities

import java.util.UUID

@JvmInline
value class OrderId(val value: String) {
    companion object {
        fun generate(): OrderId = OrderId(UUID.randomUUID().toString())
    }
}
