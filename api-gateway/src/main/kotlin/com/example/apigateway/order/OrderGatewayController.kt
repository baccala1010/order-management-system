package com.example.apigateway.order

import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.client.RestClient

@RestController
@RequestMapping("/orders")
class OrderGatewayController(
    private val restClient: RestClient,
    @Value("\${command.service.url}") private val commandServiceUrl: String,
    @Value("\${query.service.url}") private val queryServiceUrl: String
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @PostMapping
    fun create(@RequestBody payload: Any): ResponseEntity<Any> =
        proxyPost("$commandServiceUrl/orders", payload)

    @PutMapping("/{id}/status")
    fun updateStatus(@PathVariable id: Long, @RequestBody payload: Any): ResponseEntity<Any> =
        proxyPut("$commandServiceUrl/orders/$id/status", payload)

    @GetMapping
    fun readAll(): ResponseEntity<Any> = proxyGet("$queryServiceUrl/orders")

    @GetMapping("/{id}")
    fun readOne(@PathVariable id: Long): ResponseEntity<Any> = proxyGet("$queryServiceUrl/orders/$id")

    private fun proxyPost(url: String, body: Any): ResponseEntity<Any> =
        restClient.post().uri(url).body(body).retrieve().toEntity(Any::class.java)
            .also { logger.debug("POST {} -> {}", url, it.statusCode) }

    private fun proxyPut(url: String, body: Any): ResponseEntity<Any> =
        restClient.put().uri(url).body(body).retrieve().toEntity(Any::class.java)
            .also { logger.debug("PUT {} -> {}", url, it.statusCode) }

    private fun proxyGet(url: String): ResponseEntity<Any> =
        restClient.get().uri(url).retrieve().toEntity(Any::class.java)
            .also { logger.debug("GET {} -> {}", url, it.statusCode) }
}

