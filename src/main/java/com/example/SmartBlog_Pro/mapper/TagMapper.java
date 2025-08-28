package com.example.SmartBlog_Pro.mapper;

import com.example.SmartBlog_Pro.dto.TagRequest;
import com.example.SmartBlog_Pro.dto.TagResponse;
import com.example.SmartBlog_Pro.entity.Tag;
import java.util.stream.Collectors;

public class TagMapper {

    // Request → Entity (create/update)
    public static Tag toEntity(TagRequest request) {
        if (request == null) {
            return null;
        }

        Tag tag = new Tag();
        tag.setName(request.getName());
        return tag;
    }

    // Entity → Response (API output)
    public static TagResponse toResponse(Tag tag) {
        if (tag == null) {
            return null;
        }

        return new TagResponse(
                tag.getId(),
                tag.getName(),
                tag.getPosts() != null ? tag.getPosts()
                        .stream()
                        .map(post -> post.getId())
                        .collect(Collectors.toList()) : null
        );
    }
}
