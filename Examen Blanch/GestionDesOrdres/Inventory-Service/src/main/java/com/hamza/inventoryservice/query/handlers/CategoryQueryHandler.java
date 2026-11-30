package com.hamza.inventoryservice.query.handlers;

import com.hamza.inventoryservice.query.entites.Category;
import com.hamza.inventoryservice.query.repository.CategoryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class CategoryQueryHandler {

    private final CategoryRepository categoryRepository;

    public CategoryQueryHandler(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @EventHandler
    public void on(CategoryCreatedEvent event) {

        Category category = new Category(
                event.id(),
                event.name(),
                event.description()
        );

        categoryRepository.save(category);
    }
}