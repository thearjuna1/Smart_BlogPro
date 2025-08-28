package com.example.SmartBlog_Pro.service;

import com.example.SmartBlog_Pro.dto.CommentRequest;
import com.example.SmartBlog_Pro.dto.CommentResponse;
import com.example.SmartBlog_Pro.entity.AppUser;
import com.example.SmartBlog_Pro.entity.Comment;
import com.example.SmartBlog_Pro.entity.Post;
import com.example.SmartBlog_Pro.exception.ResourceNotFoundException;
import com.example.SmartBlog_Pro.mapper.CommentMapper;
import com.example.SmartBlog_Pro.repository.AppUserRepository;
import com.example.SmartBlog_Pro.repository.CommentRepository;
import com.example.SmartBlog_Pro.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {
    private final AppUserRepository appUserRepository;
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentService(AppUserRepository appUserRepository, CommentRepository commentRepository, PostRepository postRepository) {
        this.appUserRepository = appUserRepository;
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }
    public List<CommentResponse> addCommentsForUserById(Long userId, Long postId, List<CommentRequest> commentRequests) {
        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        var post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + postId));

        // Convert requests to entities and assign both user + post
        List<Comment> commentEntities = commentRequests.stream()
                .map(request -> {
                    Comment comment = CommentMapper.toEntity(request);
                    comment.setAuthor(user);   // assign user
                    comment.setPost(post);     // assign post ✅
                    return comment;
                })
                .toList();

        List<Comment> savedComments = commentRepository.saveAll(commentEntities);

        return savedComments.stream()
                .map(CommentMapper::toResponse)
                .toList();
    }


    public List<CommentResponse> getAllCommentsOfUserById(Long id ){
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No user with given id"));
        List<Comment> comments = user.getComments();
        return comments.stream().map(c ->
                CommentMapper.toResponse(c)).toList();
    }
    public List<CommentResponse> getCommentsByPostId( Long id){
        Post post = postRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Not post with given id"));
        List<Comment> comments = post.getComments();
        return comments.stream().map(c ->
                CommentMapper.toResponse(c)).toList();
    }
//    public List<CommentResponse> addCommentsForUserById(Long userId, List<CommentRequest> requests) {
//        AppUser user = appUserRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("No user with this id"));
//
//        List<Comment> comments = requests.stream()
//                .map(r -> {
//                    Comment c = CommentMapper.toEntity(r);
//                    c.addAuthor(user); // attach only user
//                    return c;
//                }).collect(Collectors.toList());
//
//        commentRepository.saveAll(comments);
//
//        return comments.stream()
//                .map(CommentMapper::toResponse)
//                .collect(Collectors.toList());
//    }
public Comment addCommentForUser(Long userId, String content) {
    AppUser user = appUserRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id "+userId));

    Comment comment = new Comment();
    comment.setContent(content);
    comment.setAuthor(user);

    return commentRepository.save(comment);
}
    public Comment addCommentForUserAndPost(Long userId, Long postId, String content) {
        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found "  + userId));

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id " + postId));

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setAuthor(user);
        comment.setPost(post);

        return commentRepository.save(comment);
    }


}
