package com.recipehub.api.features.comment.service;

import com.recipehub.api.features.comment.dto.CommentRequest;
import com.recipehub.api.features.comment.dto.CommentResponse;
import java.util.List;

public interface ICommentService {
    CommentResponse addComment(Long recipeId, CommentRequest request);
    List<CommentResponse> getCommentsByRecipe(Long recipeId);
}