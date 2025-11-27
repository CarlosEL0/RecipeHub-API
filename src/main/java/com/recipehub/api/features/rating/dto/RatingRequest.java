package com.recipehub.api.features.rating.dto;

import lombok.Data;

@Data
public class RatingRequest {
    private Long userId;
    private Integer score;
}