package com.example.SmartBlog_Pro.dto;

import java.io.Serializable;
import java.util.List;

public class TagResponse  implements Serializable {
    private Long id;
    private String name;
    private List<Long> postIds; // optional: references to posts that use this tag

    // Constructors
    public TagResponse() {}

    public TagResponse(Long id, String name, List<Long> postIds) {
        this.id = id;
        this.name = name;
        this.postIds = postIds;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public List<Long> getPostIds() {
        return postIds;
    }
    public void setPostIds(List<Long> postIds) {
        this.postIds = postIds;
    }
}
