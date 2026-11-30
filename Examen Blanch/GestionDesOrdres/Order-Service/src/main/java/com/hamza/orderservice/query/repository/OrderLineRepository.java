package com.hamza.orderservice.query.repository;

import com.hamza.orderservice.query.entities.Order;
import com.hamza.orderservice.query.entities.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderLineRepository extends JpaRepository<OrderLine,String> {
}