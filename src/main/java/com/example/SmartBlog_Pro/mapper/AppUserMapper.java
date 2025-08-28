package com.example.SmartBlog_Pro.mapper;

import com.example.SmartBlog_Pro.dto.*;
import com.example.SmartBlog_Pro.entity.AppUser;

import java.util.stream.Collectors;

public class AppUserMapper {
    public static AppUserResponse toDto(AppUser user) {
        if (user == null) {
            return null;
        }
        AppUserResponse dto = new AppUserResponse();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        return dto;
    }

    // Convert DTO → Entity
    public static AppUser toEntity(AppUserRequest dto) {
        if (dto == null) {
            return null;
        }
        AppUser user = new AppUser();
        user.setId(dto.getId());
        user.setPassword(dto.getPassword());          // be careful: normally set by JPA
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        return user;
    }
    public static AppUserResponseWithRolePostComment toResponseAll(AppUser user) {
        if (user == null) {
            return null;
        }

        return new AppUserResponseWithRolePostComment(
                user.getId(),
                user.getUsername(),
                user.getEmail(),

                // Roles -> RolesResponse
                user.getRoles() != null ? user.getRoles()
                        .stream()
                        .map(role -> new RolesResponse(role.getId(), role.getName()))
                        .collect(Collectors.toList()) : null,

                // Posts -> PostResponse
                user.getPosts() != null ? user.getPosts()
                        .stream()
                        .map(post -> new PostResponse(
                                post.getId(),
                                post.getTitle(),
                                post.getContent()
                        ))
                        .collect(Collectors.toList()) : null,

                // Comments -> CommentResponse
                user.getComments() != null ? user.getComments()
                        .stream()
                        .map(comment -> new CommentResponse(
                                comment.getId(),
                                comment.getContent()
                        ))
                        .collect(Collectors.toList()) : null
        );
    }
}
