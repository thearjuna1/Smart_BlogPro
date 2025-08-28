package com.example.SmartBlog_Pro.dto;

import java.io.Serializable;
import java.util.List;

public class PostResponse  implements Serializable {
    private Long id;
    private String title;
    private String content;
    private String authorName;          // From AppUser
    private List<String> tags;          // List of tag names
    private List<CommentResponse> comments;  // Nested comments DTO

    // Constructors
    public PostResponse() {}

    public PostResponse(Long id, String title, String content, String authorName,
                        List<String> tags, List<CommentResponse> comments) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.authorName = authorName;
        this.tags = tags;
        this.comments = comments;
    }

    public PostResponse(Long id, String title, String content) {
            this.id = id;
            this.title = title;
            this.content = content;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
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

    public List<String> getTags() {
        return tags;
    }
    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public List<CommentResponse> getComments() {
        return comments;
    }
    public void setComments(List<CommentResponse> comments) {
        this.comments = comments;
    }
}
