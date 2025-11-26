package com.recipehub.api.features.recipe.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "steps")
@Data
public class Step {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "step_number", nullable = false)
    private Integer stepNumber;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    // Relación inversa para que JPA sepa a quién pertenece
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipe_id")
    private Recipe recipe;
}