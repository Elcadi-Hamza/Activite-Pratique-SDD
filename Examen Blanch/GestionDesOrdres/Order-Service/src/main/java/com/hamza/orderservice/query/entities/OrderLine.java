package com.hamza.orderservice.query.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "order_lines")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OrderLine {

    @Id
    private String id;

    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
}