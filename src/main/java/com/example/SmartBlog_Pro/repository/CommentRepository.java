package com.example.SmartBlog_Pro.repository;

import com.example.SmartBlog_Pro.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment , Long> {
}
