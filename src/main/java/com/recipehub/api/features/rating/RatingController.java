package com.recipehub.api.features.rating;

import com.recipehub.api.features.rating.dto.RatingRequest;
import com.recipehub.api.features.rating.service.IRatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/recipes")
@RequiredArgsConstructor
public class RatingController {

    private final IRatingService ratingService;

    @PostMapping("/{recipeId}/rate")
    public ResponseEntity<Void> rateRecipe(
            @PathVariable Long recipeId,
            @RequestBody RatingRequest request) {
        ratingService.rateRecipe(recipeId, request);
        return ResponseEntity.ok().build();
    }
}