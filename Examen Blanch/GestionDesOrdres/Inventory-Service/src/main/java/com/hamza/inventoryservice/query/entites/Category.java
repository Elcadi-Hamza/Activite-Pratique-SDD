package com.hamza.inventoryservice.query.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor  @AllArgsConstructor @ToString @Builder
public class Category {

    @Id
    private String id;
    private String name;
    private String description;
}
