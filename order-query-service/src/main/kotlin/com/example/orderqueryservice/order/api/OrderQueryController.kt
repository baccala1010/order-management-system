package com.example.orderqueryservice.order.api

import com.example.orderqueryservice.order.OrderView
import com.example.orderqueryservice.order.OrderViewRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/orders")
class OrderQueryController(
    private val orderViewRepository: OrderViewRepository
) {
    @GetMapping
    fun all(): List<OrderView> = orderViewRepository.findAll()

    @GetMapping("/{id}")
    fun byId(@PathVariable id: Long): ResponseEntity<OrderView> =
        orderViewRepository.findById(id)
            .map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())
}

