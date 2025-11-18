package com.example.orderqueryservice.order

import org.springframework.stereotype.Component

@Component
class OrderViewMapper {
    fun fromPayload(payload: OrderPayload): OrderView = OrderView(
        id = payload.id,
        customerId = payload.customerId,
        productName = payload.productName,
        quantity = payload.quantity,
        status = payload.status.name,
        createdAt = payload.createdAt
    )
}

