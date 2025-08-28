package com.example.SmartBlog_Pro.repository;

import com.example.SmartBlog_Pro.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolesRepository  extends JpaRepository<Roles, Long> {
    Optional<Roles> findByName(String name);
}
