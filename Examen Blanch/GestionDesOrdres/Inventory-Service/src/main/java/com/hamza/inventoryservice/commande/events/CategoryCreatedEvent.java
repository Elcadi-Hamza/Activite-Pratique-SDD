package com.hamza.inventoryservice.commande.events;

public record CategoryCreatedEvent(
        String id,
        String name,
        String description
) {}