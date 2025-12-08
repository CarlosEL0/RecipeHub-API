package com.recipehub.api.features.recipe;

import com.recipehub.api.features.recipe.dto.RecipeDetailResponse;
import com.recipehub.api.features.recipe.dto.RecipeResponse;
import com.recipehub.api.features.recipe.model.Recipe;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class RecipeMapper {

    public RecipeResponse toResponse(Recipe recipe) {
        RecipeResponse response = new RecipeResponse();
        response.setId(recipe.getId());
        response.setTitle(recipe.getTitle());
        response.setDescription(recipe.getDescription());
        response.setImageUrl(recipe.getImageUrl());
        response.setPreparationTime(recipe.getPreparationTime());
        response.setPortions(recipe.getPortions());
        response.setAuthorName(recipe.getUser().getName());
        response.setAuthorId(recipe.getUser().getId());
        response.setPublicationDate(recipe.getPublicationDate());
        return response;
    }

    public RecipeDetailResponse toDetailResponse(Recipe recipe) {
        RecipeDetailResponse response = new RecipeDetailResponse();
        response.setId(recipe.getId());
        response.setAuthorId(recipe.getUser().getId());
        response.setTitle(recipe.getTitle());
        response.setDescription(recipe.getDescription());
        response.setPreparationTime(recipe.getPreparationTime());
        response.setPortions(recipe.getPortions());
        response.setImageUrl(recipe.getImageUrl());
        response.setAuthorName(recipe.getUser().getName());
        response.setPublicationDate(recipe.getPublicationDate());

        response.setCategories(recipe.getCategories().stream()
                .map(category -> category.getName())
                .collect(Collectors.toList()));

        response.setSteps(recipe.getSteps().stream()
                .map(step -> {
                    RecipeDetailResponse.StepDto dto = new RecipeDetailResponse.StepDto();
                    dto.setStepNumber(step.getStepNumber());
                    dto.setDescription(step.getDescription());
                    return dto;
                })
                .collect(Collectors.toList()));

        response.setIngredients(recipe.getRecipeIngredients().stream()
                .map(ri -> {
                    RecipeDetailResponse.IngredientDto dto = new RecipeDetailResponse.IngredientDto();
                    dto.setName(ri.getIngredient().getName());
                    dto.setQuantity(ri.getQuantity());
                    return dto;
                })
                .collect(Collectors.toList()));

        return response;
    }
}