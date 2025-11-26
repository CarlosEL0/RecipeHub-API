package com.recipehub.api.features.favorite;

import com.recipehub.api.features.favorite.service.IFavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final IFavoriteService favoriteService;

    @PostMapping("/{recipeId}")
    public ResponseEntity<Map<String, Boolean>> toggleFavorite(
            @PathVariable Long recipeId,
            @RequestParam Long userId) {

        boolean isFavorited = favoriteService.toggleFavorite(userId, recipeId);
        return ResponseEntity.ok(Map.of("isFavorite", isFavorited));
    }
}