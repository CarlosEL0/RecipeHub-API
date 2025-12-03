package com.recipehub.api.features.recipe.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RecipeResponse {
    private Long id;
    private String title;
    private String description;
    private String imageUrl;
    private Integer preparationTime;
    private Integer portions;
    private String authorName;
    private Long authorId;
    private LocalDateTime publicationDate;

    @JsonProperty("isFavorite")
    private boolean isFavorite;
}