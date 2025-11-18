package com.example.eventhandlerservice.order

import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.client.RestClient

@RestController
@RequestMapping("/events/orders")
class OrderEventController(
    private val restClient: RestClient,
    @Value("\${query.service.url}") private val queryServiceUrl: String
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @PostMapping
    fun handle(@RequestBody message: OrderEventMessage) {
        logger.info("Received event {}", message.type)
        when (message.type) {
            OrderEventType.ORDER_CREATED -> message.order?.let { upsert(it) }
            OrderEventType.ORDER_STATUS_CHANGED -> if (message.orderId != null && message.newStatus != null) {
                updateStatus(message.orderId, message.newStatus)
            }
        }
    }

    private fun upsert(order: OrderPayload) {
        restClient.post()
            .uri("$queryServiceUrl/internal/orders")
            .body(order)
            .retrieve()
            .toBodilessEntity()
        logger.info("Upserted order {} in read model", order.id)
    }

    private fun updateStatus(orderId: Long, status: OrderStatus) {
        restClient.put()
            .uri("$queryServiceUrl/internal/orders/$orderId/status")
            .body(status)
            .retrieve()
            .toBodilessEntity()
        logger.info("Updated order {} status in read model", orderId)
    }
}

