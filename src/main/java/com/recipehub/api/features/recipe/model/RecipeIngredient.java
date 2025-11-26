package com.recipehub.api.features.recipe.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "recipe_ingredient")
@Data
public class RecipeIngredient {

    @EmbeddedId
    private RecipeIngredientKey id = new RecipeIngredientKey();

    @ManyToOne
    @MapsId("recipeId")
    @JoinColumn(name = "recipe_id")
    private Recipe recipe;

    @ManyToOne
    @MapsId("ingredientId")
    @JoinColumn(name = "ingredient_id")
    private Ingredient ingredient;

    @Column(nullable = false, length = 100)
    private String quantity;
}