package com.example.SmartBlog_Pro.service;

import com.example.SmartBlog_Pro.dto.RolesRequest;
import com.example.SmartBlog_Pro.dto.RolesResponse;
import com.example.SmartBlog_Pro.entity.AppUser;
import com.example.SmartBlog_Pro.entity.Roles;
import com.example.SmartBlog_Pro.exception.ResourceNotFoundException;
import com.example.SmartBlog_Pro.mapper.RolesMapper;
import com.example.SmartBlog_Pro.repository.AppUserRepository;
import com.example.SmartBlog_Pro.repository.RolesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RolesService {

    private final RolesRepository rolesRepository;
    private final AppUserRepository appUserRepository;

    public RolesService(RolesRepository rolesRepository, AppUserRepository appUserRepository) {
        this.rolesRepository = rolesRepository;
        this.appUserRepository = appUserRepository;
    }

    public List<RolesResponse> addRolesForUserById(Long id, List<RolesRequest> request) {
        // 1. Fetch the user
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No user with given id " +id));

        // 2. Convert requests -> entities
        List<Roles> roles = request.stream()
                .map(RolesMapper::toEntity)
                .map(role -> {
                    // Check if role already exists in DB
                    return rolesRepository.findByName(role.getName())
                            .orElseGet(() -> rolesRepository.save(role));
                })
                .collect(Collectors.toList());

        // 3. Add roles to the user (instead of overwriting)
        user.getRoles().addAll(roles);

        // 4. Save user with updated roles
        AppUser savedUser = appUserRepository.save(user);

        // 5. Return roles as DTOs
        return savedUser.getRoles().stream()
                .map(RolesMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<RolesResponse> getRolesOfUserById(Long id) {
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id "+id));

        return user.getRoles().stream()
                .map(RolesMapper::toResponse)
                .collect(Collectors.toList());
    }
}
