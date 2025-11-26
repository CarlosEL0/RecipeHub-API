package com.recipehub.api.features.favorite.service;

public interface IFavoriteService {
    boolean toggleFavorite(Long userId, Long recipeId);
}