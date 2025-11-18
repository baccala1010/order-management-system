package com.example.ordercommandservice.order

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "orders")
data class Order(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    val customerId: Long,

    @Column(nullable = false)
    val productName: String,

    @Column(nullable = false)
    val quantity: Int,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: OrderStatus = OrderStatus.CREATED,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
)

fun Order.toPayload() = OrderPayload(
    id = requireNotNull(id),
    customerId = customerId,
    productName = productName,
    quantity = quantity,
    status = status,
    createdAt = createdAt
)
