package com.hamza.orderservice.commande.events;


import com.hamza.orderservice.commande.commande.CreateOrderCommand;

import java.time.LocalDate;
import java.util.List;

public record OrderCreatedEvent(

        String id,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        String status,
        String customerId,

        List<CreateOrderCommand.OrderLineData> orderLines
) {}