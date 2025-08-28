package com.example.SmartBlog_Pro.mapper;

import com.example.SmartBlog_Pro.dto.RolesRequest;
import com.example.SmartBlog_Pro.dto.RolesResponse;
import com.example.SmartBlog_Pro.entity.Roles;

public class RolesMapper {

    // Request → Entity (for creating/updating a role)
    public static Roles toEntity(RolesRequest request) {
        if (request == null) {
            return null;
        }

        Roles role = new Roles();
        role.setName(request.getName());
        return role;
    }

    // Entity → Response (for API output)
    public static RolesResponse toResponse(Roles role) {
        if (role == null) {
            return null;
        }

        return new RolesResponse(
                role.getId(),
                role.getName()
        );
    }
}
