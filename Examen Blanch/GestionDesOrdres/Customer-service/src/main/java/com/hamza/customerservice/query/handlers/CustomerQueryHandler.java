package com.hamza.customerservice.query.handlers;

import com.hamza.customerservice.commande.events.CustomerCreatedEvent;
import com.hamza.customerservice.query.entities.Customer;
import com.hamza.customerservice.query.repository.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomerQueryHandler {

    private final CustomerRepository customerRepository;

    public CustomerQueryHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @EventHandler
    public void on(customercreatedevent event) {

        Customer customer = new Customer(
                event.id(),
                event.nom(),
                event.adresse(),
                event.email(),
                event.telephone()
        );

        customerRepository.save(customer);
    }
}