package com.recipehub.api.features.recipe.service.impl;

import com.recipehub.api.features.recipe.RecipeMapper;
import com.recipehub.api.features.recipe.dto.CreateRecipeRequest;
import com.recipehub.api.features.recipe.dto.RecipeResponse;
import com.recipehub.api.features.recipe.model.*;
import com.recipehub.api.features.recipe.repository.*;
import com.recipehub.api.features.recipe.service.IRecipeService;
import com.recipehub.api.features.user.model.User;
import com.recipehub.api.features.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.stream.Collectors;
import com.recipehub.api.features.recipe.dto.RecipeDetailResponse;
import com.recipehub.api.features.favorite.repository.FavoriteRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements IRecipeService {

    private final RecipeRepository recipeRepository;
    private final IngredientRepository ingredientRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final RecipeMapper recipeMapper;
    private final FavoriteRepository favoriteRepository;

    @Override
    @Transactional
    public RecipeResponse createRecipe(CreateRecipeRequest request) {

        User author = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Recipe recipe = new Recipe();
        recipe.setTitle(request.getTitle());
        recipe.setDescription(request.getDescription());
        recipe.setPreparationTime(request.getPreparationTime());
        recipe.setPortions(request.getPortions());
        recipe.setImageUrl(request.getImageUrl());
        recipe.setUser(author);

        List<Category> categories = new ArrayList<>();
        for (String catName : request.getCategories()) {
            Category category = categoryRepository.findByName(catName)
                    .orElseGet(() -> {
                        Category newCat = new Category();
                        newCat.setName(catName);
                        return categoryRepository.save(newCat);
                    });
            categories.add(category);
        }
        recipe.setCategories(categories);

        recipe = recipeRepository.save(recipe);

        List<Step> steps = new ArrayList<>();
        for (int i = 0; i < request.getSteps().size(); i++) {
            Step step = new Step();
            step.setStepNumber(i + 1);
            step.setDescription(request.getSteps().get(i));
            step.setRecipe(recipe);
            steps.add(step);
        }
        recipe.setSteps(steps);

        List<RecipeIngredient> recipeIngredients = new ArrayList<>();
        for (CreateRecipeRequest.IngredientDto ingDto : request.getIngredients()) {
            Ingredient ingredient = ingredientRepository.findByName(ingDto.getName())
                    .orElseGet(() -> {
                        Ingredient newIng = new Ingredient();
                        newIng.setName(ingDto.getName());
                        return ingredientRepository.save(newIng);
                    });

            RecipeIngredient relation = new RecipeIngredient();
            relation.setRecipe(recipe);
            relation.setIngredient(ingredient);
            relation.setQuantity(ingDto.getQuantity());

            relation.getId().setRecipeId(recipe.getId());
            relation.getId().setIngredientId(ingredient.getId());

            recipeIngredients.add(relation);
        }
        recipe.setRecipeIngredients(recipeIngredients);

        recipeRepository.save(recipe);

        return recipeMapper.toResponse(recipe);
    }

    @Override
    public List<RecipeResponse> getAllRecipes(Long userId) {
        List<RecipeResponse> responses = recipeRepository.findAll()
                .stream()
                .map(recipeMapper::toResponse)
                .collect(Collectors.toList());

        if (userId != null) {
            List<Long> favoriteRecipeIds = favoriteRepository.findByUserId(userId).stream()
                    .map(fav -> fav.getRecipe().getId())
                    .collect(Collectors.toList());

            // Marcamos en true las que coincidan
            responses.forEach(r -> {
                if (favoriteRecipeIds.contains(r.getId())) {
                    r.setFavorite(true);
                }
            });
        }

        return responses;
    }

    @Override
    public RecipeDetailResponse getRecipeById(Long id) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Receta no encontrada"));
        return recipeMapper.toDetailResponse(recipe);
    }

    @Override
    public List<RecipeResponse> searchRecipes(String query) {
        if (query == null || query.isBlank()) {
            return List.of();
        }

        return recipeRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(query, query)
                .stream()
                .map(recipeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<RecipeResponse> getRecipesByAuthor(Long authorId) {
        return recipeRepository.findByUserId(authorId)
                .stream()
                .map(recipeMapper::toResponse)
                .collect(Collectors.toList());
    }
}