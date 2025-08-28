package com.example.SmartBlog_Pro.dto;

import java.io.Serializable;

public class RolesResponse  implements Serializable {
    private Long id;
    private String name;

    // Constructors
    public RolesResponse() {}

    public RolesResponse(Long id, String name) {
        this.id = id;
        this.name = name;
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
}
