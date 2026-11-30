package com.hamza.inventoryservice.query.repository;


import com.hamza.inventoryservice.query.entites.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,String> {
}