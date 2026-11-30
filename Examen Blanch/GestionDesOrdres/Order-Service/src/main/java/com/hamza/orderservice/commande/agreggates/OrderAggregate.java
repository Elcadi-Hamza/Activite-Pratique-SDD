package com.hamza.orderservice.commande.agreggates;


import com.hamza.orderservice.commande.commande.CreateOrderCommand;
import com.hamza.orderservice.commande.events.OrderCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class OrderAggregate {

    @AggregateIdentifier
    private String id;

    public OrderAggregate() {
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {

        apply(new OrderCreatedEvent(
                command.id(),
                command.orderDate(),
                command.deliveryDate(),
                command.deliveryAddress(),
                "CREE",
                command.customerId(),
                command.orderLines()
        ));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.id = event.id();
    }
}