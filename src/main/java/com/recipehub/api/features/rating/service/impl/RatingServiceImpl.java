package com.recipehub.api.features.rating.service.impl;

import com.recipehub.api.features.rating.dto.RatingRequest;
import com.recipehub.api.features.rating.model.Rating;
import com.recipehub.api.features.rating.repository.RatingRepository;
import com.recipehub.api.features.rating.service.IRatingService;
import com.recipehub.api.features.recipe.model.Recipe;
import com.recipehub.api.features.recipe.repository.RecipeRepository;
import com.recipehub.api.features.user.model.User;
import com.recipehub.api.features.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements IRatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;

    @Override
    @Transactional
    public void rateRecipe(Long recipeId, RatingRequest request) {
        if (request.getScore() < 1 || request.getScore() > 5) {
            throw new RuntimeException("La calificación debe ser entre 1 y 5");
        }

        ratingRepository.findByUserIdAndRecipeId(request.getUserId(), recipeId)
                .ifPresentOrElse(
                        existingRating -> {
                            existingRating.setScore(request.getScore());
                            ratingRepository.save(existingRating);
                        },
                        () -> {
                            User user = userRepository.findById(request.getUserId())
                                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
                            Recipe recipe = recipeRepository.findById(recipeId)
                                    .orElseThrow(() -> new RuntimeException("Receta no encontrada"));

                            Rating newRating = new Rating();
                            newRating.setScore(request.getScore());
                            newRating.setUser(user);
                            newRating.setRecipe(recipe);
                            ratingRepository.save(newRating);
                        }
                );
    }
}