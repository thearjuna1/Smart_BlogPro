package com.example.SmartBlog_Pro.controller;

import com.example.SmartBlog_Pro.dto.AppUserRequest;
import com.example.SmartBlog_Pro.dto.AppUserResponse;
import com.example.SmartBlog_Pro.dto.AppUserResponseWithRolePostComment;
import com.example.SmartBlog_Pro.entity.AppUser;
import com.example.SmartBlog_Pro.service.AppUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class AppUserController {

    @Autowired
    private AppUserService appUserService;

    // ✅ Create a new user

    @PreAuthorize("hasAnyRole('ADMIN' , 'MANAGER')")
    @PostMapping
    public ResponseEntity<AppUserResponse> createUser(@RequestBody AppUser user) {
        AppUserResponse createdUser = appUserService.createUser(user);
        return ResponseEntity.ok(createdUser);
    }

    @PreAuthorize("hasAnyRole('ADMIN' , 'MANAGER')")
    @PostMapping("/Bulk")
    public ResponseEntity<List<AppUserResponse>> addUsers(@RequestBody List<AppUserRequest> users){
        List<AppUserResponse> userResponses = appUserService.addUsers(users);
        return new ResponseEntity<>(userResponses , HttpStatus.CREATED);
    }

    // ✅ Get all users
    @PreAuthorize("hasAnyRole('ADMIN' , 'MANAGER')")
    @GetMapping
    public ResponseEntity<List<AppUserResponse>> getAllUsers() {
        List<AppUserResponse> users = appUserService.getAllUser();
        return ResponseEntity.ok(users);
    }
    @PreAuthorize("hasAnyRole('ADMIN' , 'MANAGER')")
    @GetMapping("/all")
    public ResponseEntity<List<AppUserResponse>> getAllUser(){
        return ResponseEntity.ok(appUserService.getAllUser());
    }


    @GetMapping("/{id}")
    public ResponseEntity<AppUserResponse> getUserById( @PathVariable Long id){
        return  ResponseEntity.ok(appUserService.getUserById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<AppUserResponse> updateUserById(@PathVariable Long id  , @RequestBody  AppUserRequest request){
        return ResponseEntity.ok(appUserService.updateUserById(id , request));
    }
    @PreAuthorize("hasAnyRole('ADMIN' , 'MANAGER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<AppUserResponse> deleteUserById(@PathVariable Long id){
        return  new ResponseEntity<>(appUserService.deleteById(id) , HttpStatus.OK);
    }

    @GetMapping("all/{id}")
    public ResponseEntity<AppUserResponseWithRolePostComment> getUserPostCommentsAndRolesById(@PathVariable Long id){
        return ResponseEntity.ok(appUserService.getUserPostCommentsAndRolesByUserId(id));
    }
}
