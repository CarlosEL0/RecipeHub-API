package com.recipehub.api.features.recipe.service;

import com.recipehub.api.features.recipe.dto.CreateRecipeRequest;
import com.recipehub.api.features.recipe.dto.RecipeResponse;

public interface IRecipeService {
    RecipeResponse createRecipe(CreateRecipeRequest request);
}