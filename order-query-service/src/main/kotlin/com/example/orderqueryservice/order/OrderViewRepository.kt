package com.example.orderqueryservice.order

import org.springframework.data.jpa.repository.JpaRepository

interface OrderViewRepository : JpaRepository<OrderView, Long>

