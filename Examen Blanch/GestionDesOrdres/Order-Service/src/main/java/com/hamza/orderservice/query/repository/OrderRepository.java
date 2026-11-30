package com.hamza.orderservice.query.repository;

import com.hamza.orderservice.query.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,String> {
}