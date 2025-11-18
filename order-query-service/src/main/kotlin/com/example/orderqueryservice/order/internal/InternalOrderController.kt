package com.example.orderqueryservice.order.internal

import com.example.orderqueryservice.order.OrderPayload
import com.example.orderqueryservice.order.OrderStatus
import com.example.orderqueryservice.order.OrderView
import com.example.orderqueryservice.order.OrderViewMapper
import com.example.orderqueryservice.order.OrderViewRepository
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/internal/orders")
class InternalOrderController(
    private val orderViewRepository: OrderViewRepository,
    private val orderViewMapper: OrderViewMapper
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @PostMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun upsert(@RequestBody payload: OrderPayload) {
        orderViewRepository.save(orderViewMapper.fromPayload(payload))
        logger.info("Upserted read model for order {}", payload.id)
    }

    @PutMapping("/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun updateStatus(@PathVariable id: Long, @RequestBody status: OrderStatus) {
        val existing = orderViewRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Order $id not found in read model") }
        orderViewRepository.save(existing.copy(status = status.name))
        logger.info("Updated status in read model for order {}", id)
    }
}
