package com.example.SmartBlog_Pro.dto;

import java.io.Serializable;

public class CommentResponse  implements Serializable {
    private Long id;
    private String content;
    private String authorName;   // from AppUser
    private Long postId;         // link to Post

    // Constructors
    public CommentResponse() {}

    public CommentResponse(Long id, String content, String authorName, Long postId) {
        this.id = id;
        this.content = content;
        this.authorName = authorName;
        this.postId = postId;
    }

    public CommentResponse(Long id, String content) {
        this.id = id;
        this.content = content;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }
}
