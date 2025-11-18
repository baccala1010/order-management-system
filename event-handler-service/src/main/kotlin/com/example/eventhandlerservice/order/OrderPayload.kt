package com.example.eventhandlerservice.order

import java.time.LocalDateTime

data class OrderPayload(
    val id: Long,
    val customerId: Long,
    val productName: String,
    val quantity: Int,
    val status: OrderStatus,
    val createdAt: LocalDateTime
)

