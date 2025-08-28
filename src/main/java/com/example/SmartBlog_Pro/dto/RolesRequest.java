package com.example.SmartBlog_Pro.dto;

public class RolesRequest {
    private String name;

    public RolesRequest(String name) {
        this.name = name;
    }

    public RolesRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
