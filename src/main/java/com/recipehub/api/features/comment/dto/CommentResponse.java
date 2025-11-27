package com.recipehub.api.features.comment.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentResponse {
    private Long id;
    private String text;
    private String authorName;
    private String authorProfileUrl;
    private LocalDateTime createdAt;
}