package com.hamza.orderservice.commande.controller;

import com.hamza.orderservice.commande.commande.CreateOrderCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/orders")
public class OrderCommandController {

    private final CommandGateway commandGateway;

    public OrderCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> createOrder(@RequestBody CreateOrderCommand command) {

        CreateOrderCommand newCommand = new CreateOrderCommand(
                UUID.randomUUID().toString(),
                command.orderDate(),
                command.deliveryDate(),
                command.deliveryAddress(),
                command.customerId(),
                command.orderLines()
        );

        return commandGateway.send(newCommand);
    }
}