package com.example.SmartBlog_Pro.controller;

import com.example.SmartBlog_Pro.dto.TagRequest;
import com.example.SmartBlog_Pro.dto.TagResponse;
import com.example.SmartBlog_Pro.service.TagService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    // ✅ Create a new tag
    @PostMapping
    public ResponseEntity<TagResponse> createTag(@RequestBody TagRequest request) {
        return ResponseEntity.ok(tagService.createTag(request));
    }

    // ✅ Add an existing tag to a post
    @PostMapping("/posts/{postId}/tags/{tagId}")
    public ResponseEntity<List<TagResponse>> addTagToPost(@PathVariable Long postId,
                                                          @PathVariable Long tagId) {
        return ResponseEntity.ok(tagService.addTagToPost(postId, tagId));
    }

    // ✅ Get all tags of a post
    @GetMapping("/posts/{postId}")
    public ResponseEntity<List<TagResponse>> getTagsOfPost(@PathVariable Long postId) {
        return ResponseEntity.ok(tagService.getTagsOfPost(postId));
    }
}
