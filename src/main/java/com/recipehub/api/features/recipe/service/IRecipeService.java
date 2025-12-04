package com.recipehub.api.features.recipe.service;

import com.recipehub.api.features.recipe.dto.CreateRecipeRequest;
import com.recipehub.api.features.recipe.dto.RecipeResponse;
import com.recipehub.api.features.recipe.dto.RecipeDetailResponse;
import java.util.List;

public interface IRecipeService {
    RecipeResponse createRecipe(CreateRecipeRequest request);
    RecipeResponse updateRecipe(Long id, CreateRecipeRequest request);
    void deleteRecipe(Long id);

    List<RecipeResponse> getAllRecipes(Long userId);
    RecipeDetailResponse getRecipeById(Long id);
    List<RecipeResponse> searchRecipes(String query);
    List<RecipeResponse> getRecipesByAuthor(Long authorId);

}