package com.recipehub.api.features.rating.repository;

import com.recipehub.api.features.rating.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Rating> findByUserIdAndRecipeId(Long userId, Long recipeId);

    // Opcional: Para calcular el promedio luego
    // @Query("SELECT AVG(r.score) FROM Rating r WHERE r.recipe.id = :recipeId")
    // Double getAverageRating(Long recipeId);
}