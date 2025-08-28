package com.example.SmartBlog_Pro.mapper;

import com.example.SmartBlog_Pro.dto.CommentRequest;
import com.example.SmartBlog_Pro.dto.CommentResponse;
import com.example.SmartBlog_Pro.entity.Comment;

public class CommentMapper {

    // Request → Entity (when creating/updating a comment)
    public static Comment toEntity(CommentRequest request) {
        if (request == null) {
            return null;
        }

        Comment comment = new Comment();
        comment.setContent(request.getContent());
        return comment;
    }

    // Entity → Response (for API output)
    public static CommentResponse toResponse(Comment comment) {
        if (comment == null) {
            return null;
        }

        return new CommentResponse(
                comment.getId(),
                comment.getContent(),
                comment.getAuthor() != null ? comment.getAuthor().getUsername() : null,
                comment.getPost() != null ? comment.getPost().getId() : null
        );
    }
}
