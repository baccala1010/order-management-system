package com.example.ordercommandservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.web.client.RestClient

@SpringBootApplication
class OrderCommandServiceApplication {
    @Bean
    fun restClient(): RestClient = RestClient.builder().build()
}

fun main(args: Array<String>) {
    runApplication<OrderCommandServiceApplication>(*args)
}
