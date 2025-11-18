package com.example.ordercommandservice.order.api.dto

import com.example.ordercommandservice.order.OrderStatus
import jakarta.validation.constraints.NotNull

data class UpdateOrderStatusRequest(
    @field:NotNull
    val newStatus: OrderStatus?
)

