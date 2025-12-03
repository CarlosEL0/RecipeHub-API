package com.recipehub.api.features.recipe.repository;

import com.recipehub.api.features.recipe.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    // Busca recetas donde el título O la descripción contengan el texto (ignorando mayúsculas)
    List<Recipe> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title, String description);
    List<Recipe> findByUserId(Long userId);
}