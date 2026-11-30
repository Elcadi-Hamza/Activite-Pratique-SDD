package com.hamza.customerservice.query.controller;

import com.hamza.customerservice.query.entities.Customer;
import com.hamza.customerservice.query.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerQueryController {

    private final CustomerRepository customerRepository;

    public CustomerQueryController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable String id) {
        return customerRepository.findById(id).orElse(null);
    }
}