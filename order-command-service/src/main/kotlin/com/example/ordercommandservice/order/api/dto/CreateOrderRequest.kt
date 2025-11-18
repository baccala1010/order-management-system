package com.example.ordercommandservice.order.api.dto

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class CreateOrderRequest(
    @field:NotNull
    val customerId: Long?,
    @field:NotBlank
    val productName: String?,
    @field:Min(1)
    val quantity: Int?
)

