package com.example.eventhandlerservice.order

data class OrderEventMessage(
    val type: OrderEventType,
    val order: OrderPayload? = null,
    val orderId: Long? = null,
    val newStatus: OrderStatus? = null
)

enum class OrderEventType {
    ORDER_CREATED,
    ORDER_STATUS_CHANGED
}

