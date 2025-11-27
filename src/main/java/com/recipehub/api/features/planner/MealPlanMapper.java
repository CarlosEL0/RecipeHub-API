package com.recipehub.api.features.planner;

import com.recipehub.api.features.planner.dto.MealPlanResponse;
import com.recipehub.api.features.planner.model.MealPlan;
import org.springframework.stereotype.Component;

@Component
public class MealPlanMapper {

    public MealPlanResponse toResponse(MealPlan mealPlan) {
        MealPlanResponse response = new MealPlanResponse();
        response.setId(mealPlan.getId());
        response.setDate(mealPlan.getMealDate());
        response.setMealType(mealPlan.getMealType());
        response.setRecipeId(mealPlan.getRecipe().getId());
        response.setRecipeTitle(mealPlan.getRecipe().getTitle());
        response.setPreparationTime(mealPlan.getRecipe().getPreparationTime());
        // response.setRecipeImageUrl(...) // Mapear imagen cuando esté lista
        return response;
    }
}