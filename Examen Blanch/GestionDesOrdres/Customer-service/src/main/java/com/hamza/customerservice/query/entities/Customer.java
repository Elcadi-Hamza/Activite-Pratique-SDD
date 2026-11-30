package com.hamza.customerservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "customers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString @Builder
public class Customer {

    @Id
    private String id;

    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}
