package com.recipehub.api.features.recipe.dto;

import lombok.Data;
import java.util.List;

@Data
public class CreateRecipeRequest {
    private Long userId;
    private String title;
    private String description;
    private Integer preparationTime;
    private Integer portions;
    private String imageUrl;

    private List<IngredientDto> ingredients;
    private List<String> steps;
    private List<String> categories;

    @Data
    public static class IngredientDto {
        private String name;
        private String quantity;
    }
}