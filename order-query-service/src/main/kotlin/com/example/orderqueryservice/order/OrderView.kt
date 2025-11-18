package com.example.orderqueryservice.order

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "orders_view")
data class OrderView(
    @Id
    val id: Long,
    @Column(nullable = false)
    val customerId: Long,
    @Column(nullable = false)
    val productName: String,
    @Column(nullable = false)
    val quantity: Int,
    @Column(nullable = false)
    val status: String,
    @Column(nullable = false)
    val createdAt: LocalDateTime
)

