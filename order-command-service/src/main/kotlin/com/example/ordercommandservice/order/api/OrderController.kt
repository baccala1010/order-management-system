package com.example.ordercommandservice.order.api

import com.example.ordercommandservice.order.Order
import com.example.ordercommandservice.order.OrderRepository
import com.example.ordercommandservice.order.api.dto.CreateOrderRequest
import com.example.ordercommandservice.order.api.dto.UpdateOrderStatusRequest
import com.example.ordercommandservice.order.event.InMemoryOrderEventPublisher
import com.example.ordercommandservice.order.event.OrderEvent
import com.example.ordercommandservice.order.toPayload
import jakarta.validation.Valid
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/orders")
class OrderController(
    private val orderRepository: OrderRepository,
    private val eventPublisher: InMemoryOrderEventPublisher
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @PostMapping
    @Transactional
    fun create(@Valid @RequestBody payload: CreateOrderRequest): ResponseEntity<Order> {
        val saved = orderRepository.save(
            Order(
                customerId = payload.customerId!!,
                productName = payload.productName!!,
                quantity = payload.quantity!!
            )
        )
        logger.info("Created order {}", saved.id)
        eventPublisher.publish(OrderEvent.OrderCreated(saved.toPayload()))
        return ResponseEntity.status(HttpStatus.CREATED).body(saved)
    }

    @PutMapping("/{id}/status")
    @Transactional
    fun changeStatus(
        @PathVariable id: Long,
        @Valid @RequestBody payload: UpdateOrderStatusRequest
    ): ResponseEntity<Order> {
        val order = orderRepository.findById(id).orElseThrow { IllegalArgumentException("Order $id not found") }
        val updated = order.copy(status = payload.newStatus!!)
        val saved = orderRepository.save(updated)
        logger.info("Updated order {} status to {}", id, saved.status)
        eventPublisher.publish(OrderEvent.OrderStatusChanged(id, saved.status))
        return ResponseEntity.ok(saved)
    }
}
