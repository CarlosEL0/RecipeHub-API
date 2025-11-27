package com.recipehub.api.features.comment.service.impl;

import com.recipehub.api.features.comment.CommentMapper;
import com.recipehub.api.features.comment.dto.CommentRequest;
import com.recipehub.api.features.comment.dto.CommentResponse;
import com.recipehub.api.features.comment.model.Comment;
import com.recipehub.api.features.comment.repository.CommentRepository;
import com.recipehub.api.features.comment.service.ICommentService;
import com.recipehub.api.features.recipe.model.Recipe;
import com.recipehub.api.features.recipe.repository.RecipeRepository;
import com.recipehub.api.features.user.model.User;
import com.recipehub.api.features.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements ICommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;
    private final CommentMapper commentMapper;

    @Override
    public CommentResponse addComment(Long recipeId, CommentRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RuntimeException("Receta no encontrada"));

        Comment comment = new Comment();
        comment.setText(request.getText());
        comment.setUser(user);
        comment.setRecipe(recipe);

        Comment savedComment = commentRepository.save(comment);
        return commentMapper.toResponse(savedComment);
    }

    @Override
    public List<CommentResponse> getCommentsByRecipe(Long recipeId) {
        return commentRepository.findByRecipeIdOrderByCreatedAtDesc(recipeId)
                .stream()
                .map(commentMapper::toResponse)
                .collect(Collectors.toList());
    }
}