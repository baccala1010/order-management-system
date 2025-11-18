package com.example.ordercommandservice.order.event

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import java.util.concurrent.ConcurrentLinkedQueue

@Component
class InMemoryOrderEventPublisher {
    private val logger = LoggerFactory.getLogger(javaClass)
    private val subscribers = mutableListOf<(OrderEvent) -> Unit>()
    private val queue = ConcurrentLinkedQueue<OrderEvent>()

    fun publish(event: OrderEvent) {
        queue.add(event)
        logger.info("Event queued: {}", event)
        drain()
    }

    fun subscribe(handler: (OrderEvent) -> Unit) {
        subscribers += handler
        logger.info("Registered handler {}", handler)
        drain()
    }

    private fun drain() {
        while (true) {
            val event = queue.poll() ?: break
            subscribers.forEach { handler ->
                try {
                    handler(event)
                } catch (ex: Exception) {
                    logger.error("Handler failed for event {}", event, ex)
                }
            }
        }
    }
}

