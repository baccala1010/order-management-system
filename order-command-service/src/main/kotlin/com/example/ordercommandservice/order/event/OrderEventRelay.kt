package com.example.ordercommandservice.order.event

import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient

@Component
class OrderEventRelay(
    publisher: InMemoryOrderEventPublisher,
    private val restClient: RestClient,
    @Value("\${event.handler.url}") private val eventHandlerUrl: String
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    init {
        publisher.subscribe { event ->
            try {
                relay(event)
            } catch (ex: Exception) {
                logger.error("Failed to forward event {}", event, ex)
            }
        }
    }

    private fun relay(event: OrderEvent) {
        val message = event.toMessage()
        restClient.post()
            .uri(eventHandlerUrl)
            .body(message)
            .retrieve()
            .toBodilessEntity()
        logger.info("Forwarded event {}", message.type)
    }

    private fun OrderEvent.toMessage(): OrderEventMessage = when (this) {
        is OrderEvent.OrderCreated -> OrderEventMessage(
            type = OrderEventType.ORDER_CREATED,
            order = order
        )
        is OrderEvent.OrderStatusChanged -> OrderEventMessage(
            type = OrderEventType.ORDER_STATUS_CHANGED,
            orderId = orderId,
            newStatus = newStatus
        )
    }
}
