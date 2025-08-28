package com.example.SmartBlog_Pro.entity;

import jakarta.persistence.*;

@Entity
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String content;
    @ManyToOne
    @JoinColumn(name = "app_user_id" , nullable = false)
    private AppUser author;

    public Comment() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public AppUser getAuthor() {
        return author;
    }

    public void setAuthor(AppUser author) {
        this.author = author;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    // Many-to-One with Post
    @ManyToOne
    @JoinColumn(name = "post_id", nullable = true)
    private Post post;

    public Comment(Long id, String content) {
        this.id = id;
        this.content = content;
    }
    public void addAuthor(AppUser author) {
        this.author = author;
        if (!author.getComments().contains(this)) {
            author.getComments().add(this);
        }
    }

    public void addPost(Post post) {
        this.post = post;
        if (!post.getComments().contains(this)) {
            post.getComments().add(this);
        }
    }


}
