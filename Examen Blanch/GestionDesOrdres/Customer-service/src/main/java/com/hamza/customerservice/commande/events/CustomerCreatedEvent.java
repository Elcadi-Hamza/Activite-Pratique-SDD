package com.hamza.customerservice.commande.events;

public record CustomerCreatedEvent(
        String id,
        String nom,
        String adresse,
        String email,
        String telephone
) {}