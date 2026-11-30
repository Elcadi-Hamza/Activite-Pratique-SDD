package com.hamza.inventoryservice.commande.controller;

import com.hamza.inventoryservice.commande.commande.CreateCategoryCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/categories")
public class CategoryCommandController {

    private final CommandGateway commandGateway;

    public CategoryCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> createCategory(@RequestBody CreateCategoryCommand command) {

        CreateCategoryCommand newCommand = new CreateCategoryCommand(
                UUID.randomUUID().toString(),
                command.name(),
                command.description()
        );

        return commandGateway.send(newCommand);
    }
}