package com.recipehub.api.features.planner.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MealPlanResponse {
    private Long id;
    private LocalDate date;
    private String mealType;
    private Long recipeId;
    private String recipeTitle;
    private String recipeImageUrl;
    private Integer preparationTime;
}