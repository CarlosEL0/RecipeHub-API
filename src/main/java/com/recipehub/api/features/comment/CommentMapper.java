package com.recipehub.api.features.comment;

import com.recipehub.api.features.comment.dto.CommentResponse;
import com.recipehub.api.features.comment.model.Comment;
import org.springframework.stereotype.Component;

@Component
public class CommentMapper {

    public CommentResponse toResponse(Comment comment) {
        CommentResponse response = new CommentResponse();
        response.setId(comment.getId());
        response.setText(comment.getText());
        response.setAuthorName(comment.getUser().getName());
        response.setCreatedAt(comment.getCreatedAt());
        // Aquí podríamos mapear la URL de la foto si la tuviéramos
        return response;
    }
}