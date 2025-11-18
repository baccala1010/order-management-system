package com.example.ordercommandservice.order.event

import com.example.ordercommandservice.order.OrderPayload
import com.example.ordercommandservice.order.OrderStatus

sealed class OrderEvent {
    data class OrderCreated(val order: OrderPayload) : OrderEvent()
    data class OrderStatusChanged(val orderId: Long, val newStatus: OrderStatus) : OrderEvent()
}
