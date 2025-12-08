package com.recipehub.api.features.recipe.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class RecipeDetailResponse {
    private Long id;
    private String title;
    private String description;
    private Integer preparationTime;
    private Integer portions;
    private String imageUrl;
    private String authorName;
    private LocalDateTime publicationDate;
    private List<String> categories;
    private List<IngredientDto> ingredients;
    private List<StepDto> steps;
    private Long authorId;

    @Data
    public static class IngredientDto {
        private String name;
        private String quantity;
    }

    @Data
    public static class StepDto {
        private Integer stepNumber;
        private String description;
    }
}