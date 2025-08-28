package com.example.SmartBlog_Pro.dto;

import java.io.Serializable;
import java.util.List;

public class AppUserResponseWithRolePostComment  implements Serializable  {
    private Long id;
    private String username;
    private String email;

    private List<RolesResponse> roles;
    private List<PostResponse> posts;
    private List<CommentResponse> comments;

    public AppUserResponseWithRolePostComment() {}

    public AppUserResponseWithRolePostComment(
            Long id,
            String username,
            String email,
            List<RolesResponse> roles,
            List<PostResponse> posts,
            List<CommentResponse> comments
    ) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.roles = roles;
        this.posts = posts;
        this.comments = comments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<RolesResponse> getRoles() {
        return roles;
    }

    public void setRoles(List<RolesResponse> roles) {
        this.roles = roles;
    }

    public List<PostResponse> getPosts() {
        return posts;
    }

    public void setPosts(List<PostResponse> posts) {
        this.posts = posts;
    }

    public List<CommentResponse> getComments() {
        return comments;
    }

    public void setComments(List<CommentResponse> comments) {
        this.comments = comments;
    }
}
