package com.example.SmartBlog_Pro.controller;

import com.example.SmartBlog_Pro.dto.PostRequest;
import com.example.SmartBlog_Pro.dto.PostResponse;
import com.example.SmartBlog_Pro.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }
    @PostMapping("/{id}")
    public List<PostResponse> createPostsForUserById(@PathVariable Long id , @RequestBody List<PostRequest> requestList){

       List< PostResponse > postResponses= postService.createPostsForUserById(id ,requestList);
       return  postResponses;
    }
    @GetMapping
    public List<PostResponse> getAllPostsOfUser( @RequestParam Long id){
        return  postService.getAllPostsOfUserById(id);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<PostResponse> updatePostById(@PathVariable Long id , @RequestBody PostRequest request){
        return ResponseEntity.ok(postService.updatePostById(id , request));
    }
    @GetMapping("/A/{id}")
    public  ResponseEntity<PostResponse> getPostById(@PathVariable Long id){
        return  new ResponseEntity<>( postService.getPostById(id) , HttpStatus.OK);
    }

}
