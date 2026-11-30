package com.hamza.inventoryservice.commande.commande;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateCategoryCommand(
        @TargetAggregateIdentifier
        String id,
        String name,
        String description
) {}