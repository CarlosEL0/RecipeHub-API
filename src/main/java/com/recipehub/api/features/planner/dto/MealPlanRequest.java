package com.recipehub.api.features.planner.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MealPlanRequest {
    private Long userId;
    private Long recipeId;
    private LocalDate date;
    private String mealType;
}