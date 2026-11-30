package com.hamza.customerservice.commande.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateCustomerCommand(

        @TargetAggregateIdentifier
        String id,
        String nom,
        String adresse,
        String email,
        String telephone

) {}