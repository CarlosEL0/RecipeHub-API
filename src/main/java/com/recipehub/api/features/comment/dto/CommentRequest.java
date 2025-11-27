package com.recipehub.api.features.comment.dto;

import lombok.Data;

@Data
public class CommentRequest {
    private Long userId;
    private String text;
}