package com.example.SmartBlog_Pro.service;

import com.example.SmartBlog_Pro.dto.*;
import com.example.SmartBlog_Pro.entity.AppUser;
import com.example.SmartBlog_Pro.entity.Comment;
import com.example.SmartBlog_Pro.entity.Post;
import com.example.SmartBlog_Pro.entity.Roles;
import com.example.SmartBlog_Pro.exception.ResourceNotFoundException;
import com.example.SmartBlog_Pro.mapper.AppUserMapper;
import com.example.SmartBlog_Pro.mapper.CommentMapper;
import com.example.SmartBlog_Pro.mapper.PostMapper;
import com.example.SmartBlog_Pro.mapper.RolesMapper;
import com.example.SmartBlog_Pro.repository.AppUserRepository;
import com.example.SmartBlog_Pro.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.cache.annotation.CacheEvict;


@Service
public class AppUserService {
    @Autowired
    private AppUserRepository appUserRepository;
    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    @Autowired
    private  CustomUserDetailsService userDetailsService;

    public AppUserService(AppUserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public AppUserResponse createUser(AppUser user){
        AppUser savedUser = appUserRepository.save(user);
        return AppUserMapper.toDto(savedUser);
    }

    public List<AppUserResponse>  getAllUser() {
        List<AppUser> users = appUserRepository.findAll();
        return users.stream().map(u ->
                AppUserMapper.toDto(u)).collect(Collectors.toList());
    }

//    @Cacheable(value = "users", key = "#id")
    public AppUserResponse getUserById( Long id ){
        System.out.println("👉 Fetching from DB for ID: " + id);
        AppUser  user = appUserRepository.findById(id).orElseThrow(()
                -> new ResourceNotFoundException("No user with given id is found"));
        return AppUserMapper.toDto(user);
    }

//    @CachePut(value = "users", key = "#id")
    public AppUserResponse updateUserById(Long id, AppUserRequest request) {
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));

        // ✅ Update only fields from request
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        // add other fields...

        AppUser saved = appUserRepository.save(user);
        return AppUserMapper.toDto(saved);
    }


//    @CacheEvict(value = "users", key = "#id")
    public AppUserResponse deleteById(Long id) {
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with given id is not found"));

        appUserRepository.deleteById(id);
        return AppUserMapper.toDto(user);
    }



    public List<AppUserResponse> addUsers(List<AppUserRequest> users){
        List<AppUser> res =users.stream().map(u ->
                AppUserMapper.toEntity(u)).collect(Collectors.toList());
        appUserRepository.saveAll(res);
        return res.stream().map(u ->
                AppUserMapper.toDto(u)).collect(Collectors.toList());
    }
//
    @Cacheable(value = "users", key = "#id")
    public AppUserResponseWithRolePostComment getUserPostCommentsAndRolesByUserId( Long id){
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("No user with given id" + id));
        AppUserResponseWithRolePostComment appUserAll = new AppUserResponseWithRolePostComment();
        appUserAll.setUsername(user.getUsername());
        appUserAll.setId(user.getId());
        appUserAll.setEmail(user.getEmail());
        List<Roles> rolesResponses = user.getRoles();
          List<RolesResponse> r =  rolesResponses.stream().map(k->
                RolesMapper.toResponse(k)).collect(Collectors.toList());
        appUserAll.setRoles(r);
        List<Comment> comments = user.getComments();
        List<CommentResponse> c = comments.stream().map(z -> CommentMapper.toResponse(z)).collect(Collectors.toList());
        appUserAll.setComments(c);
        List<Post> posts = user.getPosts();
        List<PostResponse> postResponses = posts.stream().map(p -> PostMapper.toResponse(p)).collect(Collectors.toList());
        appUserAll.setPosts(postResponses);
        return appUserAll;

    }
    public AuthResponse register(RegisterRequest request) {
        AppUser user = new AppUser();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        String token = jwtService.generateAccessToken(user.getUsername());
        return new AuthResponse(token , null);
    }

    public AuthResponse login(AuthRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
        } catch (BadCredentialsException ex) {
            throw ex; // Handled globally
        }

        AppUser user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String accessToken = jwtService.generateAccessToken(user.getUsername());
        String refreshToken = jwtService.generateRefreshToken(request.getUsername());

        return new AuthResponse(accessToken, refreshToken);
    }


    public AuthResponse refreshAccessToken(String refreshToken) {
        // Extract username from refresh token
        String username = jwtService.extractUsernameFromRefreshToken(refreshToken);

        // Load user details
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

        // Validate refresh token
        if (jwtService.validateRefreshToken(refreshToken, userDetails)) {
            // Generate new access token
            String newAccessToken = jwtService.generateAccessToken(userDetails.getUsername());

            return new AuthResponse(newAccessToken, refreshToken);
        } else {
            throw new ResourceNotFoundException("Invalid Refresh Token " +refreshToken);
        }
    }
}
