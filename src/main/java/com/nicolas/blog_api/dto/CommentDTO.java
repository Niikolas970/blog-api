package com.nicolas.blog_api.dto;

import com.nicolas.blog_api.model.Comment;

import java.time.LocalDateTime;

public class CommentDTO {

    private Long id;
    private String text;
    private LocalDateTime createdAt;
    private Long postId;

    public CommentDTO() {
    }

    public CommentDTO(Long id, String text, LocalDateTime createdAt, Long postId) {
        this.id = id;
        this.text = text;
        this.createdAt = createdAt;
        this.postId = postId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public static CommentDTO fromEntity(Comment comment) {
        return new CommentDTO(
                comment.getId(),
                comment.getText(),
                comment.getCreatedAt(),
                comment.getPost().getId()
        );
    }

    public Comment toEntity() {
        Comment comment = new Comment();

        comment.setId(this.id);
        comment.setText(this.text);
        comment.setCreatedAt(this.createdAt);

        return comment;
    }
}