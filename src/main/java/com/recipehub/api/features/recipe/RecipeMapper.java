package com.recipehub.api.features.recipe;

import com.recipehub.api.features.recipe.dto.RecipeResponse;
import com.recipehub.api.features.recipe.model.Recipe;
import org.springframework.stereotype.Component;

@Component
public class RecipeMapper {

    public RecipeResponse toResponse(Recipe recipe) {
        RecipeResponse response = new RecipeResponse();
        response.setId(recipe.getId());
        response.setTitle(recipe.getTitle());
        response.setAuthorName(recipe.getUser().getName());
        response.setPublicationDate(recipe.getPublicationDate());
        return response;
    }
}