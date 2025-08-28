package com.example.SmartBlog_Pro.service;

import com.example.SmartBlog_Pro.dto.TagRequest;
import com.example.SmartBlog_Pro.dto.TagResponse;
import com.example.SmartBlog_Pro.entity.Post;
import com.example.SmartBlog_Pro.entity.Tag;
import com.example.SmartBlog_Pro.exception.ResourceNotFoundException;
import com.example.SmartBlog_Pro.mapper.TagMapper;
import com.example.SmartBlog_Pro.repository.PostRepository;
import com.example.SmartBlog_Pro.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TagService {
    private final TagRepository tagRepository;
    private final PostRepository postRepository;

    public TagService(TagRepository tagRepository, PostRepository postRepository) {
        this.tagRepository = tagRepository;
        this.postRepository = postRepository;
    }


    // Create a tag
    public TagResponse createTag(TagRequest request) {
        Tag tag = new Tag();
        tag.setName(request.getName());
        Tag savedTag = tagRepository.save(tag);
        return TagMapper.toResponse(savedTag);
    }

    // Add tag to post
    public List<TagResponse> addTagToPost(Long postId, Long tagId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not found"));

        post.addTag(tag);
        postRepository.save(post);

        // return all tags of that post as DTOs
        return post.getTags()
                .stream()
                .map(TagMapper::toResponse)
                .collect(Collectors.toList());
    }

    // Get tags of a post
    public List<TagResponse> getTagsOfPost(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        return post.getTags()
                .stream()
                .map(TagMapper::toResponse)
                .collect(Collectors.toList());
    }
}
