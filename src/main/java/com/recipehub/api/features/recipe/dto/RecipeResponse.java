package com.recipehub.api.features.recipe.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RecipeResponse {
    private Long id;
    private String title;
    private String authorName;
    private LocalDateTime publicationDate;
}