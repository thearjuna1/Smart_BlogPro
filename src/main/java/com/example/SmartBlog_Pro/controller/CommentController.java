package com.example.SmartBlog_Pro.controller;

import com.example.SmartBlog_Pro.dto.CommentRequest;
import com.example.SmartBlog_Pro.dto.CommentResponse;
import com.example.SmartBlog_Pro.entity.Comment;
import com.example.SmartBlog_Pro.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/comments")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/comments/{userId}/{postId}")
    public ResponseEntity<List<CommentResponse>> addCommentsForUserById(
            @PathVariable Long userId,
            @PathVariable Long postId,
            @RequestBody List<CommentRequest> requests) {
        return ResponseEntity.ok(commentService.addCommentsForUserById(userId, postId, requests));
    }


    @GetMapping("/{id}")
    public List<CommentResponse> getAllCommentsOfUserById(@PathVariable Long id) {
        return commentService.getAllCommentsOfUserById(id);
    }

    @GetMapping("/posts/{postId}")
    public ResponseEntity<List<CommentResponse>> getCommentsByPostId(Long postId) {
        return ResponseEntity.ok(commentService.getCommentsByPostId(postId));
    }
//    @PostMapping("/{userId}/comments")
//    public ResponseEntity<List<CommentResponse>> addCommentsForUser(
//            @PathVariable Long userId,
//            @RequestBody List<CommentRequest> requests) {
//
//        List<CommentResponse> responses = commentService.addCommentsForUserById(userId, requests);
//        return ResponseEntity.ok(responses);
//    }
    @PostMapping("/user/{userId}")
    public ResponseEntity<Comment> addCommentForUser(
            @PathVariable Long userId,
            @RequestBody CommentRequest request) {
        return ResponseEntity.ok(commentService.addCommentForUser(userId, request.getContent()));
    }

    // Add comment for User + Post
    @PostMapping("/user/{userId}/post/{postId}")
    public ResponseEntity<Comment> addCommentForUserAndPost(
            @PathVariable Long userId,
            @PathVariable Long postId,
            @RequestBody CommentRequest request) {
        return ResponseEntity.ok(commentService.addCommentForUserAndPost(userId, postId, request.getContent()));
    }
}
