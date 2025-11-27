package com.recipehub.api.features.rating.service;

import com.recipehub.api.features.rating.dto.RatingRequest;

public interface IRatingService {
    void rateRecipe(Long recipeId, RatingRequest request);
}