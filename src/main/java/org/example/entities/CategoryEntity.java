package org.example.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "tblCategories")
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 150,nullable = false)
    private String name;
    @Column(name = "data_created",nullable = false)
    private LocalDateTime dataCreated;

    public CategoryEntity() {
        this.dataCreated = LocalDateTime.now();
    }

    public CategoryEntity(String name) {
        this.dataCreated = LocalDateTime.now();
        this.name = name;
    }
}
