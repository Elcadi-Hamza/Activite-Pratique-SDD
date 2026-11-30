package com.hamza.customerservice.commande.controller;

import com.hamza.customerservice.commande.commands.CreateCustomerCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/customers")
public class CustomerCommandController {
    @Autowired
    private CommandGateway commandGateway;


    @PostMapping
    public CompletableFuture<String> createCustomer(@RequestBody CreateCustomerCommand command) {

        CreateCustomerCommand newCommand = new CreateCustomerCommand(
                UUID.randomUUID().toString(),
                command.nom(),
                command.adresse(),
                command.email(),
                command.telephone()
        );

        return commandGateway.send(newCommand);
    }
}