package com.recipehub.api.features.comment;

import com.recipehub.api.features.comment.dto.CommentRequest;
import com.recipehub.api.features.comment.dto.CommentResponse;
import com.recipehub.api.features.comment.service.ICommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/recipes")
@RequiredArgsConstructor
public class CommentController {

    private final ICommentService commentService;

    @PostMapping("/{recipeId}/comments")
    public ResponseEntity<CommentResponse> addComment(
            @PathVariable Long recipeId,
            @RequestBody CommentRequest request) {
        return new ResponseEntity<>(commentService.addComment(recipeId, request), HttpStatus.CREATED);
    }

    @GetMapping("/{recipeId}/comments")
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Long recipeId) {
        return ResponseEntity.ok(commentService.getCommentsByRecipe(recipeId));
    }
}