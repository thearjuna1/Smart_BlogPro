package com.example.SmartBlog_Pro.controller;

import com.example.SmartBlog_Pro.dto.RolesRequest;
import com.example.SmartBlog_Pro.dto.RolesResponse;
import com.example.SmartBlog_Pro.service.RolesService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/roles")
public class RolesController {

    private final RolesService rolesService;

    public RolesController(RolesService rolesService) {
        this.rolesService = rolesService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<List<RolesResponse>> addRolesForUser(
            @PathVariable Long userId,
            @RequestBody List<RolesRequest> request) {
        List<RolesResponse> roles = rolesService.addRolesForUserById(userId, request);
        return ResponseEntity.ok(roles);
    }


    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')") // restrict access to only ADMIN/MANAGER
    public ResponseEntity<List<RolesResponse>> getRolesOfUser(@PathVariable Long userId) {
        List<RolesResponse> roles = rolesService.getRolesOfUserById(userId);
        return ResponseEntity.ok(roles);
    }
}
