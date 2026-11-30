package com.hamza.orderservice.commande.commande;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;
import java.util.List;

public record CreateOrderCommand(

        @TargetAggregateIdentifier
        String id,

        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        String customerId,

        List<OrderLineData> orderLines
) {
    public record OrderLineData(
            String productId,
            int quantity,
            double unitPrice,
            double discount
    ) {}
}