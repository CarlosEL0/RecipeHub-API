package com.recipehub.api.features.favorite.service.impl;

import com.recipehub.api.features.favorite.model.Favorite;
import com.recipehub.api.features.favorite.model.FavoriteKey;
import com.recipehub.api.features.favorite.repository.FavoriteRepository;
import com.recipehub.api.features.favorite.service.IFavoriteService;
import com.recipehub.api.features.recipe.model.Recipe;
import com.recipehub.api.features.recipe.repository.RecipeRepository;
import com.recipehub.api.features.user.model.User;
import com.recipehub.api.features.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements IFavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;

    @Override
    @Transactional
    public boolean toggleFavorite(Long userId, Long recipeId) {
        FavoriteKey key = new FavoriteKey(userId, recipeId);

        if (favoriteRepository.existsById(key)) {
            favoriteRepository.deleteById(key);
            return false;
        } else {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            Recipe recipe = recipeRepository.findById(recipeId)
                    .orElseThrow(() -> new RuntimeException("Receta no encontrada"));

            Favorite favorite = new Favorite();
            favorite.setId(key);
            favorite.setUser(user);
            favorite.setRecipe(recipe);
            favoriteRepository.save(favorite);
            return true;
        }
    }
}