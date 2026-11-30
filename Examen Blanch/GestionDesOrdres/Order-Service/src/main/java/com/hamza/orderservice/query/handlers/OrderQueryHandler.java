package com.hamza.orderservice.query.handlers;

import com.hamza.orderservice.commande.events.OrderCreatedEvent;
import com.hamza.orderservice.query.entities.Order;
import com.hamza.orderservice.query.entities.OrderLine;
import com.hamza.orderservice.query.repository.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class OrderQueryHandler {

    private final OrderRepository orderRepository;

    public OrderQueryHandler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {

        Order order = new Order();

        order.setId(event.id());
        order.setOrderDate(event.orderDate());
        order.setDeliveryDate(event.deliveryDate());
        order.setDeliveryAddress(event.deliveryAddress());
        order.setStatus(event.status());
        order.setCustomerId(event.customerId());

        event.orderLines().forEach(line -> {

            OrderLine orderLine = new OrderLine();

            orderLine.setId(UUID.randomUUID().toString());
            orderLine.setProductId(line.productId());
            orderLine.setQuantity(line.quantity());
            orderLine.setUnitPrice(line.unitPrice());
            orderLine.setDiscount(line.discount());

            orderLine.setOrder(order);

            order.getOrderLines().add(orderLine);
        });

        orderRepository.save(order);
    }
}