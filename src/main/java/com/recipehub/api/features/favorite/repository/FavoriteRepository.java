package com.recipehub.api.features.favorite.repository;

import com.recipehub.api.features.favorite.model.Favorite;
import com.recipehub.api.features.favorite.model.FavoriteKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, FavoriteKey> {
    List<Favorite> findByUserId(Long userId);
}