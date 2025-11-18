package com.example.apigateway

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.web.client.RestClient

@SpringBootApplication
class ApiGatewayApplication {
    @Bean
    fun restClient(): RestClient = RestClient.builder().build()
}

fun main(args: Array<String>) {
    runApplication<ApiGatewayApplication>(*args)
}
