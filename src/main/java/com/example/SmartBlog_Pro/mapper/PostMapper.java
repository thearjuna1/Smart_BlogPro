package com.example.SmartBlog_Pro.mapper;

import com.example.SmartBlog_Pro.dto.*;
import com.example.SmartBlog_Pro.entity.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;
@Component
public class PostMapper {

    // Request → Entity (for creating/updating a Post)
    public static Post toEntity(PostRequest request) {
        if (request == null) {
            return null;
        }

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        return post;
    }

    // Entity → Response (for API output)
    public static PostResponse toResponse(Post post) {
        if (post == null) {
            return null;
        }

        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),

                // Author name
                post.getAuthor() != null ? post.getAuthor().getUsername() : null,

                // Tags (assume you have Set<Tag> tags in Post entity)
                post.getTags() != null ? post.getTags()
                        .stream()
                        .map(Tag::getName)   // take tag names
                        .collect(Collectors.toList()) : null,

                // Comments → CommentResponse (reuse CommentMapper)
                post.getComments() != null ? post.getComments()
                        .stream()
                        .map(CommentMapper::toResponse)
                        .collect(Collectors.toList()) : null
        );
    }
}
