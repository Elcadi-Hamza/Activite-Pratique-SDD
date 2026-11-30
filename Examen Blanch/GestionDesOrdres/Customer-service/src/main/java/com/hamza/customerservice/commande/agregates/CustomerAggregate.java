package com.hamza.customerservice.commande.agregates;

import com.hamza.customerservice.commande.commands.CreateCustomerCommand;
import com.hamza.customerservice.commande.events.CustomerCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;
    private String name;

    // Constructeur obligatoire pour Axon
    public CustomerAggregate() {
    }

    // Réception de la commande
    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {

        apply(new CustomerCreatedEvent(
                command.id(),
                command.nom(),
                command.adresse(),
                command.email(),
                command.telephone()
        ));
    }

    // Application de l'événement
    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.id = event.id();
        this.name=event.nom();
    }
}