package com.example.SmartBlog_Pro.service;

import com.example.SmartBlog_Pro.dto.PostRequest;
import com.example.SmartBlog_Pro.dto.PostResponse;
import com.example.SmartBlog_Pro.entity.AppUser;
import com.example.SmartBlog_Pro.entity.Post;
import com.example.SmartBlog_Pro.exception.ResourceNotFoundException;
import com.example.SmartBlog_Pro.mapper.PostMapper;
import com.example.SmartBlog_Pro.repository.AppUserRepository;
import com.example.SmartBlog_Pro.repository.PostRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {
    private final AppUserRepository appUserRepository;
    private final PostRepository postRepository;
    private final PostMapper postMapper;

    public PostService(AppUserRepository appUserRepository, PostRepository postRepository, PostMapper postMapper) {
        this.appUserRepository = appUserRepository;
        this.postRepository = postRepository;
        this.postMapper = postMapper;
    }
    public List<PostResponse> createPostsForUserById(Long id, List<PostRequest> postRequests) {
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<Post> posts = postRequests.stream()
                .map(p -> {
                    Post post = PostMapper.toEntity(p);
                    user.addPost(post); // ✅ maintain relationship
                    return post;
                })
                .collect(Collectors.toList());

        // save all posts (user is already updated with them)
        List<Post> savedPosts = postRepository.saveAll(posts);

        // return list of DTOs
        return savedPosts.stream()
                .map(PostMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<PostResponse> getAllPostsOfUserById(Long id){
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Not found"));
        List< Post > posts = user.getPosts();
        List<PostResponse> allPosts = posts.stream()
                .map(p -> PostMapper.toResponse(p)).collect(Collectors.toList());
        return allPosts;
    }

    public PostResponse updatePostById(Long id , PostRequest request){
        Post post = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No post is found with given id"));
        post.setContent(request.getContent());
        post.setTitle(request.getTitle());
        post.setId(id);
        Post saved = postRepository.save(post);
        return PostMapper.toResponse(saved);
    }
    @Cacheable(value = "posts" , key = "#id")
    public PostResponse getPostById(Long id){
        System.out.println("Fetching from the database");
        Post post = postRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Not found"));
        return  PostMapper.toResponse(post);
    }

}

