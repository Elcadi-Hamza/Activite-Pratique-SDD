package com.hamza.inventoryservice.query.controller;


import com.hamza.inventoryservice.query.entites.Category;
import com.hamza.inventoryservice.query.repository.CategoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryQueryController {

    private final CategoryRepository categoryRepository;

    public CategoryQueryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable String id) {
        return categoryRepository.findById(id).orElse(null);
    }
}